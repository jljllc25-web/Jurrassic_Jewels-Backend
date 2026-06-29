-- Widen config_value from VARCHAR(500) to TEXT to support larger JSON payloads (site content, etc.)
ALTER TABLE booking_config MODIFY config_value TEXT NOT NULL;
