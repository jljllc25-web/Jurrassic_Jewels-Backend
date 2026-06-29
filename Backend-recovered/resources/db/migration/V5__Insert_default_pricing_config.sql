-- Insert default pricing configuration values
-- V5__Insert_default_pricing_config.sql

-- Insert default deposit per guest if not exists
INSERT IGNORE INTO booking_config (config_key, config_value, description) 
VALUES ('deposit_per_guest', '350.0', 'Default deposit amount per guest');

-- Insert default total per guest if not exists
INSERT IGNORE INTO booking_config (config_key, config_value, description) 
VALUES ('total_per_guest', '2500.0', 'Default total amount per guest');
