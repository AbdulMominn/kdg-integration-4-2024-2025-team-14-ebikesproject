-- Insert sample data into the 'users' table
INSERT INTO users (address, email, name, password, phone_number, role)
VALUES -- password = 12345678
    ('123 Main St, Cityville', 'johndoe@example.com', 'John Doe', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', '+1234567890', 'SUPERADMIN');