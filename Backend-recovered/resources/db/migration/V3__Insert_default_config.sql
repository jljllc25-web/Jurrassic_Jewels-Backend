-- Insert default configuration values
-- V3__Insert_default_config.sql

-- Insert default max capacity if not exists
INSERT IGNORE INTO booking_config (config_key, config_value, description) 
VALUES ('max_capacity', '10', 'Maximum number of anglers allowed per day');

-- Insert default hold duration if not exists
INSERT IGNORE INTO booking_config (config_key, config_value, description) 
VALUES ('hold_duration_minutes', '5', 'Hold duration for booking holds in minutes');

-- Insert default admin user if not exists
INSERT IGNORE INTO users (username, email, password, first_name, last_name, phone_number, role, is_active) 
VALUES ('admin', 'admin@jurassicjewels.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'Admin', 'User', '555-0000', 'ADMIN', TRUE);

-- Insert test users if not exists
INSERT IGNORE INTO users (username, email, password, first_name, last_name, phone_number, role, is_active) 
VALUES ('test', 'test@example.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'Test', 'User', '555-0123', 'USER', TRUE);

INSERT IGNORE INTO users (username, email, password, first_name, last_name, phone_number, role, is_active) 
VALUES ('test2', 'test2@example.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'Test', 'User 2', '555-0123', 'USER', TRUE);
