-- Create booking_queries table
-- V7__Create_booking_queries_table.sql

CREATE TABLE IF NOT EXISTS booking_queries (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    booking_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    query_message TEXT NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'NEW',
    admin_response TEXT NULL,
    admin_notes TEXT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NULL,
    responded_at TIMESTAMP NULL,
    FOREIGN KEY (booking_id) REFERENCES bookings(id) ON DELETE CASCADE,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Create indexes for better performance
CREATE INDEX idx_booking_queries_booking_id ON booking_queries(booking_id);
CREATE INDEX idx_booking_queries_user_id ON booking_queries(user_id);
CREATE INDEX idx_booking_queries_status ON booking_queries(status);
CREATE INDEX idx_booking_queries_created_at ON booking_queries(created_at);
