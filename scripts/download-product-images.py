#!/usr/bin/env python3
"""Download representative product images for warehouse seed products.

Default source: Wikipedia / Wikimedia Commons public image API (no API key needed).
Reads product names from src/main/resources/db/migration/V3__seed_goods_data.sql
or uses explicit --products values.
"""

from __future__ import annotations

import argparse
import json
import re
import sys
import unicodedata
import urllib.error
import urllib.parse
import urllib.request
from pathlib import Path

USER_AGENT = "warehouse-management-system-image-fetcher/1.0 (https://localhost)"

# Curated Wikipedia page titles (lang, title) for reliable product photos.
CURATED_SOURCES: dict[str, tuple[str, str]] = {
    "Apple": ("en", "Apple"),
    "Banana": ("en", "Banana"),
    "Cherry": ("en", "Cherry"),
    "Dưa lưới": ("en", "Cantaloupe"),
    "Cam sành Tiền Giang": ("en", "Orange_(fruit)"),
    "Xoài Cát Hòa Lộc": ("en", "Mango"),
    "Thanh long ruột đỏ": ("en", "Pitaya"),
    "Sầu riêng Ri6": ("en", "Durian"),
    "Bưởi da xanh Bến Tre": ("en", "Pomelo"),
}


def slugify(value: str) -> str:
    """Convert Vietnamese/Unicode product name into an ASCII kebab-case slug."""
    normalized = value.replace("đ", "d").replace("Đ", "D")
    normalized = unicodedata.normalize("NFKD", normalized)
    ascii_text = normalized.encode("ascii", "ignore").decode("ascii")
    slug = re.sub(r"[^a-zA-Z0-9]+", "-", ascii_text).strip("-").lower()
    return slug or "product"


def extract_products_from_seed_sql(sql_path: Path) -> list[str]:
    """Extract product names inserted in V3__seed_goods_data.sql."""
    content = sql_path.read_text(encoding="utf-8")
    pattern = re.compile(
        r"INSERT\s+INTO\s+products\s*\([^)]*\)\s*SELECT\s+'([^']+)'",
        re.IGNORECASE,
    )
    seen: set[str] = set()
    products: list[str] = []
    for match in pattern.finditer(content):
        name = match.group(1).strip()
        if name and name not in seen:
            seen.add(name)
            products.append(name)
    return products


def fetch_json(url: str) -> dict:
    req = urllib.request.Request(url, headers={"User-Agent": USER_AGENT})
    with urllib.request.urlopen(req, timeout=20) as resp:
        return json.loads(resp.read().decode("utf-8"))


def find_wikipedia_thumbnail(lang: str, title: str, width: int = 800) -> str | None:
    params = urllib.parse.urlencode(
        {
            "action": "query",
            "titles": title,
            "prop": "pageimages",
            "pithumbsize": str(width),
            "redirects": "1",
            "format": "json",
        }
    )
    url = f"https://{lang}.wikipedia.org/w/api.php?{params}"
    data = fetch_json(url)
    pages = data.get("query", {}).get("pages", {})
    for page in pages.values():
        thumb = page.get("thumbnail", {}).get("source")
        if thumb:
            return thumb
    return None


def search_commons_image(query: str, width: int = 800) -> str | None:
    params = urllib.parse.urlencode(
        {
            "action": "query",
            "generator": "search",
            "gsrsearch": query,
            "gsrnamespace": "6",
            "gsrlimit": "5",
            "prop": "imageinfo",
            "iiprop": "url|mime",
            "iiurlwidth": str(width),
            "format": "json",
        }
    )
    url = f"https://commons.wikimedia.org/w/api.php?{params}"
    data = fetch_json(url)
    pages = data.get("query", {}).get("pages", {})
    for page in pages.values():
        infos = page.get("imageinfo", [])
        for info in infos:
            mime = info.get("mime", "")
            if mime in ("image/jpeg", "image/png", "image/webp"):
                return info.get("thumburl") or info.get("url")
    return None


def resolve_image_url(product_name: str, width: int = 800) -> str | None:
    if product_name in CURATED_SOURCES:
        lang, title = CURATED_SOURCES[product_name]
        url = find_wikipedia_thumbnail(lang, title, width)
        if url:
            return url
    return search_commons_image(product_name, width)


def infer_extension(url: str, content_type: str | None) -> str:
    if content_type:
        ct = content_type.split(";")[0].strip().lower()
        if ct == "image/png":
            return ".png"
        if ct == "image/webp":
            return ".webp"
        if ct in ("image/jpeg", "image/jpg"):
            return ".jpg"
    path = urllib.parse.urlparse(url).path.lower()
    for ext in (".png", ".webp", ".jpeg", ".jpg"):
        if path.endswith(ext):
            return ".jpg" if ext == ".jpeg" else ext
    return ".jpg"


def download_file(url: str, target_stem: Path) -> Path:
    req = urllib.request.Request(url, headers={"User-Agent": USER_AGENT})
    with urllib.request.urlopen(req, timeout=30) as resp:
        data = resp.read()
        ext = infer_extension(url, resp.headers.get("Content-Type"))
    target = target_stem.with_suffix(ext)
    target.write_bytes(data)
    return target


def main() -> int:
    repo_root = Path(__file__).resolve().parent.parent
    default_sql = repo_root / "src/main/resources/db/migration/V3__seed_goods_data.sql"
    default_out = repo_root / "uploads/products"

    parser = argparse.ArgumentParser(description="Download product images locally.")
    parser.add_argument(
        "--seed-sql",
        type=Path,
        default=default_sql,
        help="Path to V3 seed SQL file (default: %(default)s)",
    )
    parser.add_argument(
        "--output-dir",
        type=Path,
        default=default_out,
        help="Directory to store downloaded images (default: %(default)s)",
    )
    parser.add_argument(
        "--width",
        type=int,
        default=800,
        help="Preferred thumbnail width in pixels (default: %(default)s)",
    )
    parser.add_argument(
        "--products",
        nargs="*",
        help="Optional explicit list of product names instead of reading seed SQL",
    )
    args = parser.parse_args()

    products = (
        args.products
        if args.products
        else extract_products_from_seed_sql(args.seed_sql)
    )
    if not products:
        print("No products found to download.", file=sys.stderr)
        return 1

    args.output_dir.mkdir(parents=True, exist_ok=True)
    manifest: list[dict[str, str]] = []
    failures = 0

    for name in products:
        slug = slugify(name)
        try:
            image_url = resolve_image_url(name, args.width)
            if not image_url:
                print(f"[MISS] {name}: no suitable image found", file=sys.stderr)
                failures += 1
                continue
            saved_path = download_file(image_url, args.output_dir / slug)
            size_kb = saved_path.stat().st_size / 1024
            print(f"[OK]   {name} -> {saved_path.name} ({size_kb:.1f} KB)")
            manifest.append(
                {
                    "productName": name,
                    "file": saved_path.name,
                    "sourceUrl": image_url,
                }
            )
        except (urllib.error.URLError, TimeoutError, OSError) as exc:
            print(f"[ERR]  {name}: {exc}", file=sys.stderr)
            failures += 1

    manifest_path = args.output_dir / "manifest.json"
    manifest_path.write_text(
        json.dumps(manifest, ensure_ascii=False, indent=2) + "\n",
        encoding="utf-8",
    )
    print(f"\nDownloaded {len(manifest)}/{len(products)} images to {args.output_dir}")
    print(f"Manifest saved to {manifest_path}")
    return 1 if failures else 0


if __name__ == "__main__":
    sys.exit(main())
