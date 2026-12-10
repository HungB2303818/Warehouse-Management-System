-- ==============================================================================
-- V5__add_product_image_url.sql
-- Add optional image_url column to products for storing product image path/URL.
-- ==============================================================================

ALTER TABLE products
    ADD COLUMN image_url VARCHAR(500) NULL AFTER name;
