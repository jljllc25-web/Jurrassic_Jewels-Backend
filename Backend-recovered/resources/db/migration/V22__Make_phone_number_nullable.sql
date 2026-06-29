-- Make phone_number nullable to support guest registrations
ALTER TABLE users MODIFY COLUMN phone_number VARCHAR(20) NULL;
