-- Add cancellation and refund tracking fields to bookings
-- V14__Add_cancellation_and_refund_fields.sql

ALTER TABLE bookings
    ADD COLUMN cancellation_reason VARCHAR(255) NULL,
    ADD COLUMN cancelled_at TIMESTAMP NULL,
    ADD COLUMN refund_status VARCHAR(20) NULL DEFAULT 'NONE',
    ADD COLUMN refund_amount DECIMAL(10,2) NULL,
    ADD COLUMN refund_processed_at TIMESTAMP NULL,
    ADD COLUMN refund_intuit_tid VARCHAR(255) NULL;
