-- Payment failures log for refunds/voids follow-up
-- V4__Payment_failures.sql

CREATE TABLE IF NOT EXISTS payment_failures (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    payment_id VARCHAR(255) NULL,
    realm_id VARCHAR(255) NULL,
    user_id BIGINT NULL,
    booking_date VARCHAR(50) NULL,
    guests INT NULL,
    amount VARCHAR(50) NULL,
    reason VARCHAR(50) NOT NULL,
    needs_refund BOOLEAN NOT NULL DEFAULT FALSE,
    message TEXT NULL,
    intuit_tid VARCHAR(255) NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_pf_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE SET NULL
);

CREATE INDEX idx_pf_needs_refund ON payment_failures(needs_refund);
CREATE INDEX idx_pf_payment_id ON payment_failures(payment_id);
CREATE INDEX idx_pf_created_at ON payment_failures(created_at);


