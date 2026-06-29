-- Migration: Add email notification tracking columns to bookings table
-- Version: V17
-- Description: Adds columns to track sent confirmation and reminder emails (72hr and 24hr)
-- Author: System
-- Date: 2025-10-30

-- Add email notification tracking columns to bookings table
ALTER TABLE bookings
ADD COLUMN confirmation_email_sent BOOLEAN NOT NULL DEFAULT FALSE COMMENT 'Whether confirmation email has been sent',
ADD COLUMN reminder_72hr_sent BOOLEAN NOT NULL DEFAULT FALSE COMMENT 'Whether 72-hour reminder email has been sent',
ADD COLUMN reminder_24hr_sent BOOLEAN NOT NULL DEFAULT FALSE COMMENT 'Whether 24-hour reminder email has been sent';

-- Create index on selectedDate for efficient reminder queries
CREATE INDEX idx_bookings_selected_date ON bookings(selected_date);

-- Create index on reminder flags for efficient reminder queries
CREATE INDEX idx_bookings_reminder_flags ON bookings(selected_date, booking_status, reminder_72hr_sent, reminder_24hr_sent);

