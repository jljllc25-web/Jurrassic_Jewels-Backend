-- Booking holds and date locks for temporary slot blocking
-- V2__Booking_holds_and_locks.sql

-- Booking holds table for temporary slot reservations
CREATE TABLE IF NOT EXISTS booking_holds (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NULL,
    selected_date DATE NOT NULL,
    number_of_guests INT NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    expires_at TIMESTAMP NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE SET NULL
);

-- Booking date locks table for pessimistic locking during hold creation
CREATE TABLE IF NOT EXISTS booking_date_locks (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    lock_date DATE NOT NULL UNIQUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Create indexes for better performance
CREATE INDEX idx_booking_hold_date ON booking_holds(selected_date);
CREATE INDEX idx_booking_hold_status ON booking_holds(status);
CREATE INDEX idx_booking_hold_expires ON booking_holds(expires_at);
CREATE INDEX idx_booking_hold_user_date ON booking_holds(user_id, selected_date);

CREATE UNIQUE INDEX idx_booking_date_lock_date ON booking_date_locks(lock_date);
