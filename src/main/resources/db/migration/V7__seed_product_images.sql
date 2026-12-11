-- ==============================================================================
-- V7__seed_product_images.sql
-- Populate Cloudinary image_url and image_public_id for seeded products.
-- Idempotent: only updates rows that do not already have an image_url.
-- ==============================================================================

UPDATE products
SET image_url = 'https://res.cloudinary.com/swa99ecl/image/upload/v1796908720/warehouse/products/apple.jpg',
    image_public_id = 'warehouse/products/apple'
WHERE name = 'Apple' AND image_url IS NULL;

UPDATE products
SET image_url = 'https://res.cloudinary.com/swa99ecl/image/upload/v1796908722/warehouse/products/banana.jpg',
    image_public_id = 'warehouse/products/banana'
WHERE name = 'Banana' AND image_url IS NULL;

UPDATE products
SET image_url = 'https://res.cloudinary.com/swa99ecl/image/upload/v1796908724/warehouse/products/cherry.jpg',
    image_public_id = 'warehouse/products/cherry'
WHERE name = 'Cherry' AND image_url IS NULL;

UPDATE products
SET image_url = 'https://res.cloudinary.com/swa99ecl/image/upload/v1796908726/warehouse/products/dua-luoi.jpg',
    image_public_id = 'warehouse/products/dua-luoi'
WHERE name = 'Dưa lưới' AND image_url IS NULL;

UPDATE products
SET image_url = 'https://res.cloudinary.com/swa99ecl/image/upload/v1796908727/warehouse/products/cam-sanh-tien-giang.jpg',
    image_public_id = 'warehouse/products/cam-sanh-tien-giang'
WHERE name = 'Cam sành Tiền Giang' AND image_url IS NULL;

UPDATE products
SET image_url = 'https://res.cloudinary.com/swa99ecl/image/upload/v1796908729/warehouse/products/xoai-cat-hoa-loc.jpg',
    image_public_id = 'warehouse/products/xoai-cat-hoa-loc'
WHERE name = 'Xoài Cát Hòa Lộc' AND image_url IS NULL;

UPDATE products
SET image_url = 'https://res.cloudinary.com/swa99ecl/image/upload/v1796908731/warehouse/products/thanh-long-ruot-do.jpg',
    image_public_id = 'warehouse/products/thanh-long-ruot-do'
WHERE name = 'Thanh long ruột đỏ' AND image_url IS NULL;

UPDATE products
SET image_url = 'https://res.cloudinary.com/swa99ecl/image/upload/v1796908733/warehouse/products/sau-rieng-ri6.jpg',
    image_public_id = 'warehouse/products/sau-rieng-ri6'
WHERE name = 'Sầu riêng Ri6' AND image_url IS NULL;

UPDATE products
SET image_url = 'https://res.cloudinary.com/swa99ecl/image/upload/v1796908735/warehouse/products/buoi-da-xanh-ben-tre.jpg',
    image_public_id = 'warehouse/products/buoi-da-xanh-ben-tre'
WHERE name = 'Bưởi da xanh Bến Tre' AND image_url IS NULL;
