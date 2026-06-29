CREATE INDEX idx_booking_date_status ON bookings(selected_date, booking_status);
CREATE INDEX idx_booking_email_unsent ON bookings(confirmation_email_sent, booking_status, payment_id);
CREATE INDEX idx_booking_hold_composite ON booking_holds(selected_date, status, expires_at);
