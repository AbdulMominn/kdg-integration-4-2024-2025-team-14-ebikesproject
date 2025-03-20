-- Insert sample data into the 'users' table
INSERT INTO users (name, email, phone_number, address, password, role)
VALUES
    ('John Doe', 'john.doe@example.com', '123-456-7890', '123 Main St', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'SUPERADMIN'),
    ('Jane Smith', 'jane.smith@example.com', '987-654-3210', '456 Oak St', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'ADMINISTRATOR'),
    ('Alice Johnson', 'alice.johnson@example.com', '555-123-4567', '789 Pine St', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Bob Brown', 'bob.brown@example.com', '444-789-0123', '101 Birch St', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'CUSTOMER');

INSERT INTO vehicles (brand, model, chassis_number, vehicle_type, motor_type)
VALUES
    ('Brand1', 'Model1', '123ABC', 'EBIKE', 'Electric'),
    ('Brand2', 'Model2', '456DEF', 'SCOOTER', 'Gasoline');
