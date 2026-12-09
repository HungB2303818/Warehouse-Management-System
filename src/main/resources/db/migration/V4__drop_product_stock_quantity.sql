-- ==============================================================================
-- V4__drop_product_stock_quantity.sql
--
-- Normalise inventory to 3NF: products.stock_quantity is derived data (it equals
-- SUM(batches.remaining_quantity) for the product), so it is removed from the
-- master table. batches.remaining_quantity becomes the single source of truth.
--
-- Before dropping the column, any stock that exists ONLY in products.stock_quantity
-- (e.g. the V3 seed products, which have no batches) is converted to an
-- "opening stock" import so no quantity is lost:
--   1 import receipt -> 1 import_detail per product -> 1 batch (OPEN-<product_id>)
-- Products that already have batches are skipped; their batches are authoritative.
--
-- Opening-stock rows use unit_price = 0 (cost unknown) and a placeholder expiry of
-- today + 365 days. Adjust them manually if the real values are known.
-- ==============================================================================

SET @opening_receipt_id = NULL;

-- 1. One opening-stock receipt (only when there is something to migrate).
INSERT INTO import_receipts (employee_id, supplier_id, total_amount, created_at)
SELECT (SELECT MIN(employee_id) FROM employees),
       (SELECT MIN(supplier_id) FROM suppliers),
       0.00,
       NOW(6)
FROM DUAL
WHERE EXISTS (SELECT 1 FROM employees)
  AND EXISTS (SELECT 1 FROM suppliers)
  AND EXISTS (SELECT 1
              FROM products p
              WHERE p.stock_quantity > 0
                AND NOT EXISTS (SELECT 1 FROM batches b WHERE b.product_id = p.product_id));

SET @opening_receipt_id = IF(ROW_COUNT() > 0, LAST_INSERT_ID(), NULL);

-- 2. One import detail per product that has stock but no batch yet.
INSERT INTO import_details (import_id, product_id, quantity, unit_price, subtotal, expiry_date)
SELECT @opening_receipt_id,
       p.product_id,
       p.stock_quantity,
       0.00,
       0.00,
       DATE_ADD(CURDATE(), INTERVAL 365 DAY)
FROM products p
WHERE @opening_receipt_id IS NOT NULL
  AND p.stock_quantity > 0
  AND NOT EXISTS (SELECT 1 FROM batches b WHERE b.product_id = p.product_id);

-- 3. One batch per opening-stock detail.
INSERT INTO batches (batch_number, import_date, expiry_date, remaining_quantity, import_detail_id, product_id)
SELECT CONCAT('OPEN-', LPAD(d.product_id, 5, '0')),
       NOW(6),
       d.expiry_date,
       d.quantity,
       d.id,
       d.product_id
FROM import_details d
WHERE @opening_receipt_id IS NOT NULL
  AND d.import_id = @opening_receipt_id;

-- 4. Drop the derived column.
ALTER TABLE products DROP COLUMN stock_quantity;
