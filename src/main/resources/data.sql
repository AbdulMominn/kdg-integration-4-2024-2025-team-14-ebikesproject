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
    ('Brand2', 'Model2', '456DEF', 'SCOOTER', 'Gasoline'),
    ('Brand3', 'Model3', '789GHI', 'EBIKE', 'Manual'),
    ('Brand4', 'Model4', '101JKL', 'SCOOTER', 'Gasoline'),
    ('Brand5', 'Model5', '112MNO', 'EBIKE', 'Electric'),
    ('Brand6', 'Model6', '131PQR', 'SCOOTER', 'Electric');

INSERT INTO uservehicles (user_id, vehicle_id, purchase_date, mileage)
VALUES
    (
        (SELECT users.user_id FROM users WHERE email = 'john.doe@example.com'),
        (SELECT vehicles.vehicle_id FROM vehicles WHERE chassis_number = '123ABC'),
        '2023-01-15',
        1200
    ),
    (
        (SELECT users.user_id FROM users WHERE email = 'jane.smith@example.com'),
        (SELECT vehicles.vehicle_id FROM vehicles WHERE chassis_number = '456DEF'),
        '2022-11-10',
        3000
    ),
    (
        (SELECT users.user_id FROM users WHERE email = 'alice.johnson@example.com'),
        (SELECT vehicles.vehicle_id FROM vehicles WHERE chassis_number = '789GHI'),
        '2023-05-20',
        800
    ),
    (
        (SELECT users.user_id FROM users WHERE email = 'bob.brown@example.com'),
        (SELECT vehicles.vehicle_id FROM vehicles WHERE chassis_number = '101JKL'),
        '2023-07-01',
        1500
    ),
    (
        (SELECT users.user_id FROM users WHERE email = 'john.doe@example.com'),
        (SELECT vehicles.vehicle_id FROM vehicles WHERE chassis_number = '112MNO'),
        '2024-01-05',
        400
    ),
    (
        (SELECT users.user_id FROM users WHERE email = 'jane.smith@example.com'),
        (SELECT vehicles.vehicle_id FROM vehicles WHERE chassis_number = '131PQR'),
        '2024-02-18',
        600
    );