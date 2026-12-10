-- ==============================================================================
-- V6__add_product_image_public_id.sql
-- Add optional image_public_id column to products for Cloudinary asset cleanup.
-- ==============================================================================

ALTER TABLE products
    ADD COLUMN image_public_id VARCHAR(255) NULL AFTER image_url;
