-- ==============================================================================
-- V3__seed_goods_data.sql
-- Seed initial product catalog, categories, suppliers, and customers
-- ==============================================================================

-- 1. Seed Categories (Danh mục hàng hóa)
INSERT INTO categories (category_id, name, created_at)
VALUES 
    (1, 'Tropical', NOW(6)),
    (2, 'Fruit', NOW(6)),
    (3, 'Vegetable', NOW(6)),
    (4, 'Meat', NOW(6)),
    (5, 'Rice & Noodle', NOW(6)),
    (6, 'Beverage', NOW(6))
ON DUPLICATE KEY UPDATE name = VALUES(name);

-- 2. Seed Suppliers (Nhà cung cấp)
INSERT INTO suppliers (supplier_name, phone, email, address, status)
SELECT 'John Pork', '0901928374', 'pork@dalatfarm.com', 'Đà Lạt, Lâm Đồng', 'ACTIVE'
WHERE NOT EXISTS (SELECT 1 FROM suppliers WHERE email = 'pork@dalatfarm.com');

INSERT INTO suppliers (supplier_name, phone, email, address, status)
SELECT 'Test Company', '0911223344', 'supplier@company.com', 'TP. Hồ Chí Minh', 'ACTIVE'
WHERE NOT EXISTS (SELECT 1 FROM suppliers WHERE email = 'supplier@company.com');

INSERT INTO suppliers (supplier_name, phone, email, address, status)
SELECT 'HTX Nông Sản Đà Lạt', '02633821999', 'dalatfarm@coop.vn', '12 Phan Chu Trinh, Đà Lạt', 'ACTIVE'
WHERE NOT EXISTS (SELECT 1 FROM suppliers WHERE email = 'dalatfarm@coop.vn');

INSERT INTO suppliers (supplier_name, phone, email, address, status)
SELECT 'Vựa Trái Cây Miền Tây', '02923838485', 'mientayfruit@fruit.vn', 'Cái Răng, Cần Thơ', 'ACTIVE'
WHERE NOT EXISTS (SELECT 1 FROM suppliers WHERE email = 'mientayfruit@fruit.vn');

-- 3. Seed Customers (Khách hàng)
INSERT INTO customers (business_name, contact_person, phone, email, address, customer_type, status, created_at)
SELECT 'Công ty TNHH Nông Sản Xanh', 'Nguyễn Văn Minh', '0901234561', 'minh.nguyen@nongsanxanh.vn', '12 Lê Lợi, Quận 1, TP.HCM', 'DISTRIBUTION', 'ACTIVE', NOW(6)
WHERE NOT EXISTS (SELECT 1 FROM customers WHERE email = 'minh.nguyen@nongsanxanh.vn');

INSERT INTO customers (business_name, contact_person, phone, email, address, customer_type, status, created_at)
SELECT 'Siêu thị Mega Mall', 'Trần Thị Lan', '0912345672', 'lan.tran@megamall.vn', '45 Võ Văn Ngân, TP Thủ Đức, TP.HCM', 'SUPERMARKET', 'ACTIVE', NOW(6)
WHERE NOT EXISTS (SELECT 1 FROM customers WHERE email = 'lan.tran@megamall.vn');

INSERT INTO customers (business_name, contact_person, phone, email, address, customer_type, status, created_at)
SELECT 'Cửa hàng tiện lợi T-Mart', 'Lê Hoàng Bách', '0987654323', 'bach.le@tmart.vn', '78 Nguyễn Đình Chiểu, Quận 3, TP.HCM', 'RETAILER', 'ACTIVE', NOW(6)
WHERE NOT EXISTS (SELECT 1 FROM customers WHERE email = 'bach.le@tmart.vn');

INSERT INTO customers (business_name, contact_person, phone, email, address, customer_type, status, created_at)
SELECT 'Nhà hàng Biển Đông', 'Phạm Thu Hương', '0934567894', 'huong.pham@biendong.vn', '90 Trần Phú, Nha Trang, Khánh Hòa', 'RESTAURANT', 'ACTIVE', NOW(6)
WHERE NOT EXISTS (SELECT 1 FROM customers WHERE email = 'huong.pham@biendong.vn');

INSERT INTO customers (business_name, contact_person, phone, email, address, customer_type, status, created_at)
SELECT 'Đại lý Phân phối Tín Phát', 'Hoàng Ngọc Trai', '0945678905', 'trai.hoang@tinphat.vn', '120 Hùng Vương, Đà Nẵng', 'DISTRIBUTION', 'ACTIVE', NOW(6)
WHERE NOT EXISTS (SELECT 1 FROM customers WHERE email = 'trai.hoang@tinphat.vn');

INSERT INTO customers (business_name, contact_person, phone, email, address, customer_type, status, created_at)
SELECT 'Chuỗi nhà hàng Hoa Sen', 'Bùi Thị Yến', '0909876548', 'yen.bui@hoasen.vn', '88 Lý Tự Trọng, Quận 1, TP.HCM', 'RESTAURANT', 'ACTIVE', NOW(6)
WHERE NOT EXISTS (SELECT 1 FROM customers WHERE email = 'yen.bui@hoasen.vn');

INSERT INTO customers (business_name, contact_person, phone, email, address, customer_type, status, created_at)
SELECT 'Cửa hàng rau sạch Organica', 'Hồ Tấn Phát', '0956789010', 'phat.ho@organica.vn', '22 Hai Bà Trưng, Đà Lạt, Lâm Đồng', 'RETAILER', 'ACTIVE', NOW(6)
WHERE NOT EXISTS (SELECT 1 FROM customers WHERE email = 'phat.ho@organica.vn');

-- 4. Seed Products (Hàng hóa / Sản phẩm)
INSERT INTO products (name, stock_quantity, unit, status, category_id, created_at, updated_at)
SELECT 'Apple', 20.00, 'BOX', 'ACTIVE', c.category_id, NOW(6), NOW(6)
FROM categories c WHERE c.name = 'Tropical'
AND NOT EXISTS (SELECT 1 FROM products WHERE name = 'Apple');

INSERT INTO products (name, stock_quantity, unit, status, category_id, created_at, updated_at)
SELECT 'Banana', 50.00, 'KG', 'ACTIVE', c.category_id, NOW(6), NOW(6)
FROM categories c WHERE c.name = 'Tropical'
AND NOT EXISTS (SELECT 1 FROM products WHERE name = 'Banana');

INSERT INTO products (name, stock_quantity, unit, status, category_id, created_at, updated_at)
SELECT 'Cherry', 30.00, 'KG', 'ACTIVE', c.category_id, NOW(6), NOW(6)
FROM categories c WHERE c.name = 'Fruit'
AND NOT EXISTS (SELECT 1 FROM products WHERE name = 'Cherry');

INSERT INTO products (name, stock_quantity, unit, status, category_id, created_at, updated_at)
SELECT 'Dưa lưới', 40.00, 'KG', 'ACTIVE', c.category_id, NOW(6), NOW(6)
FROM categories c WHERE c.name = 'Fruit'
AND NOT EXISTS (SELECT 1 FROM products WHERE name = 'Dưa lưới');

INSERT INTO products (name, stock_quantity, unit, status, category_id, created_at, updated_at)
SELECT 'Cam sành Tiền Giang', 100.00, 'KG', 'ACTIVE', c.category_id, NOW(6), NOW(6)
FROM categories c WHERE c.name = 'Fruit'
AND NOT EXISTS (SELECT 1 FROM products WHERE name = 'Cam sành Tiền Giang');

INSERT INTO products (name, stock_quantity, unit, status, category_id, created_at, updated_at)
SELECT 'Xoài Cát Hòa Lộc', 85.00, 'KG', 'ACTIVE', c.category_id, NOW(6), NOW(6)
FROM categories c WHERE c.name = 'Tropical'
AND NOT EXISTS (SELECT 1 FROM products WHERE name = 'Xoài Cát Hòa Lộc');

INSERT INTO products (name, stock_quantity, unit, status, category_id, created_at, updated_at)
SELECT 'Thanh long ruột đỏ', 60.00, 'KG', 'ACTIVE', c.category_id, NOW(6), NOW(6)
FROM categories c WHERE c.name = 'Fruit'
AND NOT EXISTS (SELECT 1 FROM products WHERE name = 'Thanh long ruột đỏ');

INSERT INTO products (name, stock_quantity, unit, status, category_id, created_at, updated_at)
SELECT 'Sầu riêng Ri6', 25.00, 'KG', 'ACTIVE', c.category_id, NOW(6), NOW(6)
FROM categories c WHERE c.name = 'Tropical'
AND NOT EXISTS (SELECT 1 FROM products WHERE name = 'Sầu riêng Ri6');

INSERT INTO products (name, stock_quantity, unit, status, category_id, created_at, updated_at)
SELECT 'Bưởi da xanh Bến Tre', 70.00, 'KG', 'ACTIVE', c.category_id, NOW(6), NOW(6)
FROM categories c WHERE c.name = 'Fruit'
AND NOT EXISTS (SELECT 1 FROM products WHERE name = 'Bưởi da xanh Bến Tre');
