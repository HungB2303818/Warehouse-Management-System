-- ==============================================================================
-- V8__seed_diverse_products.sql
-- Add 2 new categories (Seafood, Dairy & Egg) and 20 diverse products with
-- Cloudinary image_url and image_public_id.
-- ==============================================================================

-- 1. New Categories
INSERT INTO categories (name, created_at)
SELECT 'Seafood', NOW(6)
WHERE NOT EXISTS (SELECT 1 FROM categories WHERE name = 'Seafood');

INSERT INTO categories (name, created_at)
SELECT 'Dairy & Egg', NOW(6)
WHERE NOT EXISTS (SELECT 1 FROM categories WHERE name = 'Dairy & Egg');

-- 2. Vegetable (4 products)
INSERT INTO products (name, image_url, image_public_id, unit, status, category_id, created_at, updated_at)
SELECT 'Cà rốt Đà Lạt',
       'https://res.cloudinary.com/swa99ecl/image/upload/v1796993708/warehouse/products/ca-rot-da-lat.jpg',
       'warehouse/products/ca-rot-da-lat',
       'KG', 'ACTIVE', c.category_id, NOW(6), NOW(6)
FROM categories c
WHERE c.name = 'Vegetable'
  AND NOT EXISTS (SELECT 1 FROM products WHERE name = 'Cà rốt Đà Lạt');

INSERT INTO products (name, image_url, image_public_id, unit, status, category_id, created_at, updated_at)
SELECT 'Khoai tây Đà Lạt',
       'https://res.cloudinary.com/swa99ecl/image/upload/v1796993711/warehouse/products/khoai-tay-da-lat.jpg',
       'warehouse/products/khoai-tay-da-lat',
       'KG', 'ACTIVE', c.category_id, NOW(6), NOW(6)
FROM categories c
WHERE c.name = 'Vegetable'
  AND NOT EXISTS (SELECT 1 FROM products WHERE name = 'Khoai tây Đà Lạt');

INSERT INTO products (name, image_url, image_public_id, unit, status, category_id, created_at, updated_at)
SELECT 'Bông cải xanh',
       'https://res.cloudinary.com/swa99ecl/image/upload/v1796993712/warehouse/products/bong-cai-xanh.jpg',
       'warehouse/products/bong-cai-xanh',
       'KG', 'ACTIVE', c.category_id, NOW(6), NOW(6)
FROM categories c
WHERE c.name = 'Vegetable'
  AND NOT EXISTS (SELECT 1 FROM products WHERE name = 'Bông cải xanh');

INSERT INTO products (name, image_url, image_public_id, unit, status, category_id, created_at, updated_at)
SELECT 'Cà chua bi',
       'https://res.cloudinary.com/swa99ecl/image/upload/v1796993714/warehouse/products/ca-chua-bi.jpg',
       'warehouse/products/ca-chua-bi',
       'KG', 'ACTIVE', c.category_id, NOW(6), NOW(6)
FROM categories c
WHERE c.name = 'Vegetable'
  AND NOT EXISTS (SELECT 1 FROM products WHERE name = 'Cà chua bi');

-- 3. Meat (3 products)
INSERT INTO products (name, image_url, image_public_id, unit, status, category_id, created_at, updated_at)
SELECT 'Thịt ba rọi heo',
       'https://res.cloudinary.com/swa99ecl/image/upload/v1796993716/warehouse/products/thit-ba-roi-heo.jpg',
       'warehouse/products/thit-ba-roi-heo',
       'KG', 'ACTIVE', c.category_id, NOW(6), NOW(6)
FROM categories c
WHERE c.name = 'Meat'
  AND NOT EXISTS (SELECT 1 FROM products WHERE name = 'Thịt ba rọi heo');

INSERT INTO products (name, image_url, image_public_id, unit, status, category_id, created_at, updated_at)
SELECT 'Ức gà phi lê',
       'https://res.cloudinary.com/swa99ecl/image/upload/v1796993719/warehouse/products/uc-ga-phi-le.jpg',
       'warehouse/products/uc-ga-phi-le',
       'KG', 'ACTIVE', c.category_id, NOW(6), NOW(6)
FROM categories c
WHERE c.name = 'Meat'
  AND NOT EXISTS (SELECT 1 FROM products WHERE name = 'Ức gà phi lê');

INSERT INTO products (name, image_url, image_public_id, unit, status, category_id, created_at, updated_at)
SELECT 'Thăn bò Úc',
       'https://res.cloudinary.com/swa99ecl/image/upload/v1796993721/warehouse/products/than-bo-uc.jpg',
       'warehouse/products/than-bo-uc',
       'KG', 'ACTIVE', c.category_id, NOW(6), NOW(6)
FROM categories c
WHERE c.name = 'Meat'
  AND NOT EXISTS (SELECT 1 FROM products WHERE name = 'Thăn bò Úc');

-- 4. Seafood (3 products)
INSERT INTO products (name, image_url, image_public_id, unit, status, category_id, created_at, updated_at)
SELECT 'Tôm sú tươi',
       'https://res.cloudinary.com/swa99ecl/image/upload/v1796993723/warehouse/products/tom-su-tuoi.jpg',
       'warehouse/products/tom-su-tuoi',
       'KG', 'ACTIVE', c.category_id, NOW(6), NOW(6)
FROM categories c
WHERE c.name = 'Seafood'
  AND NOT EXISTS (SELECT 1 FROM products WHERE name = 'Tôm sú tươi');

INSERT INTO products (name, image_url, image_public_id, unit, status, category_id, created_at, updated_at)
SELECT 'Phi lê cá hồi',
       'https://res.cloudinary.com/swa99ecl/image/upload/v1796993725/warehouse/products/phi-le-ca-hoi.jpg',
       'warehouse/products/phi-le-ca-hoi',
       'KG', 'ACTIVE', c.category_id, NOW(6), NOW(6)
FROM categories c
WHERE c.name = 'Seafood'
  AND NOT EXISTS (SELECT 1 FROM products WHERE name = 'Phi lê cá hồi');

INSERT INTO products (name, image_url, image_public_id, unit, status, category_id, created_at, updated_at)
SELECT 'Mực ống tươi',
       'https://res.cloudinary.com/swa99ecl/image/upload/v1796993727/warehouse/products/muc-ong-tuoi.jpg',
       'warehouse/products/muc-ong-tuoi',
       'KG', 'ACTIVE', c.category_id, NOW(6), NOW(6)
FROM categories c
WHERE c.name = 'Seafood'
  AND NOT EXISTS (SELECT 1 FROM products WHERE name = 'Mực ống tươi');

-- 5. Rice & Noodle (3 products)
INSERT INTO products (name, image_url, image_public_id, unit, status, category_id, created_at, updated_at)
SELECT 'Gạo ST25 Sóc Trăng',
       'https://res.cloudinary.com/swa99ecl/image/upload/v1796993730/warehouse/products/gao-st25-soc-trang.jpg',
       'warehouse/products/gao-st25-soc-trang',
       'BAG', 'ACTIVE', c.category_id, NOW(6), NOW(6)
FROM categories c
WHERE c.name = 'Rice & Noodle'
  AND NOT EXISTS (SELECT 1 FROM products WHERE name = 'Gạo ST25 Sóc Trăng');

INSERT INTO products (name, image_url, image_public_id, unit, status, category_id, created_at, updated_at)
SELECT 'Phở khô truyền thống',
       'https://res.cloudinary.com/swa99ecl/image/upload/v1796993732/warehouse/products/pho-kho-truyen-thong.jpg',
       'warehouse/products/pho-kho-truyen-thong',
       'BAG', 'ACTIVE', c.category_id, NOW(6), NOW(6)
FROM categories c
WHERE c.name = 'Rice & Noodle'
  AND NOT EXISTS (SELECT 1 FROM products WHERE name = 'Phở khô truyền thống');

INSERT INTO products (name, image_url, image_public_id, unit, status, category_id, created_at, updated_at)
SELECT 'Mì trứng cao cấp',
       'https://res.cloudinary.com/swa99ecl/image/upload/v1796993734/warehouse/products/mi-trung-cao-cap.jpg',
       'warehouse/products/mi-trung-cao-cap',
       'BOX', 'ACTIVE', c.category_id, NOW(6), NOW(6)
FROM categories c
WHERE c.name = 'Rice & Noodle'
  AND NOT EXISTS (SELECT 1 FROM products WHERE name = 'Mì trứng cao cấp');

-- 6. Beverage (4 products)
INSERT INTO products (name, image_url, image_public_id, unit, status, category_id, created_at, updated_at)
SELECT 'Cà phê rang xay Đắk Lắk',
       'https://res.cloudinary.com/swa99ecl/image/upload/v1796993737/warehouse/products/ca-phe-rang-xay-dak-lak.jpg',
       'warehouse/products/ca-phe-rang-xay-dak-lak',
       'BAG', 'ACTIVE', c.category_id, NOW(6), NOW(6)
FROM categories c
WHERE c.name = 'Beverage'
  AND NOT EXISTS (SELECT 1 FROM products WHERE name = 'Cà phê rang xay Đắk Lắk');

INSERT INTO products (name, image_url, image_public_id, unit, status, category_id, created_at, updated_at)
SELECT 'Trà xanh Thái Nguyên',
       'https://res.cloudinary.com/swa99ecl/image/upload/v1796993739/warehouse/products/tra-xanh-thai-nguyen.jpg',
       'warehouse/products/tra-xanh-thai-nguyen',
       'BOX', 'ACTIVE', c.category_id, NOW(6), NOW(6)
FROM categories c
WHERE c.name = 'Beverage'
  AND NOT EXISTS (SELECT 1 FROM products WHERE name = 'Trà xanh Thái Nguyên');

INSERT INTO products (name, image_url, image_public_id, unit, status, category_id, created_at, updated_at)
SELECT 'Nước dừa tươi đóng hộp',
       'https://res.cloudinary.com/swa99ecl/image/upload/v1796993742/warehouse/products/nuoc-dua-tuoi-dong-hop.jpg',
       'warehouse/products/nuoc-dua-tuoi-dong-hop',
       'BOX', 'ACTIVE', c.category_id, NOW(6), NOW(6)
FROM categories c
WHERE c.name = 'Beverage'
  AND NOT EXISTS (SELECT 1 FROM products WHERE name = 'Nước dừa tươi đóng hộp');

INSERT INTO products (name, image_url, image_public_id, unit, status, category_id, created_at, updated_at)
SELECT 'Nước khoáng thiên nhiên',
       'https://res.cloudinary.com/swa99ecl/image/upload/v1796993744/warehouse/products/nuoc-khoang-thien-nhien.jpg',
       'warehouse/products/nuoc-khoang-thien-nhien',
       'CRATE', 'ACTIVE', c.category_id, NOW(6), NOW(6)
FROM categories c
WHERE c.name = 'Beverage'
  AND NOT EXISTS (SELECT 1 FROM products WHERE name = 'Nước khoáng thiên nhiên');

-- 7. Dairy & Egg (3 products)
INSERT INTO products (name, image_url, image_public_id, unit, status, category_id, created_at, updated_at)
SELECT 'Trứng gà ta',
       'https://res.cloudinary.com/swa99ecl/image/upload/v1796993746/warehouse/products/trung-ga-ta.jpg',
       'warehouse/products/trung-ga-ta',
       'BOX', 'ACTIVE', c.category_id, NOW(6), NOW(6)
FROM categories c
WHERE c.name = 'Dairy & Egg'
  AND NOT EXISTS (SELECT 1 FROM products WHERE name = 'Trứng gà ta');

INSERT INTO products (name, image_url, image_public_id, unit, status, category_id, created_at, updated_at)
SELECT 'Sữa tươi tiệt trùng',
       'https://res.cloudinary.com/swa99ecl/image/upload/v1796993748/warehouse/products/sua-tuoi-tiet-trung.jpg',
       'warehouse/products/sua-tuoi-tiet-trung',
       'BOX', 'ACTIVE', c.category_id, NOW(6), NOW(6)
FROM categories c
WHERE c.name = 'Dairy & Egg'
  AND NOT EXISTS (SELECT 1 FROM products WHERE name = 'Sữa tươi tiệt trùng');

INSERT INTO products (name, image_url, image_public_id, unit, status, category_id, created_at, updated_at)
SELECT 'Phô mai Cheddar',
       'https://res.cloudinary.com/swa99ecl/image/upload/v1796993750/warehouse/products/pho-mai-cheddar.jpg',
       'warehouse/products/pho-mai-cheddar',
       'G', 'ACTIVE', c.category_id, NOW(6), NOW(6)
FROM categories c
WHERE c.name = 'Dairy & Egg'
  AND NOT EXISTS (SELECT 1 FROM products WHERE name = 'Phô mai Cheddar');
