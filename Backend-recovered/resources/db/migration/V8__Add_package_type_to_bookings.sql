-- Add package_type column to bookings table
-- V8__Add_package_type_to_bookings.sql

-- Add package_type column to bookings table
ALTER TABLE bookings ADD COLUMN package_type VARCHAR(20) NOT NULL DEFAULT 'STANDARD';

-- Add index for better performance on package_type queries
CREATE INDEX idx_bookings_package_type ON bookings(package_type);
