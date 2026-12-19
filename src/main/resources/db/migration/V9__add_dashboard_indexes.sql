-- ==============================================================================
-- V9__add_dashboard_indexes.sql
-- Add indexes to support dashboard metrics, batch expiry alerts, and recent receipts.
-- ==============================================================================

CREATE INDEX ix_batches_expiry_remaining
    ON batches (expiry_date, remaining_quantity);

CREATE INDEX ix_import_receipts_created_at
    ON import_receipts (created_at);

CREATE INDEX ix_export_receipts_created_at
    ON export_receipts (created_at);