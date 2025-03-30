-- Insert sample data into the 'users' table
INSERT INTO users (name, email, phone_number, address, password, role)
VALUES
    ('John Doe', 'john.doe@example.com', '123-456-7890', '123 Main St', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'SUPERADMIN'),
    ('Jane Smith', 'jane.smith@example.com', '987-654-3210', '456 Oak St', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'ADMINISTRATOR'),
    ('Alice Johnson', 'alice.johnson@example.com', '555-123-4567', '789 Pine St', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Bob Brown', 'bob.brown@example.com', '444-789-0123', '101 Birch St', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'CUSTOMER');

INSERT INTO vehicles (brand, model, chassis_number, production_year, vehicle_type, motor_type, bike_size, mileage, gear_type, battery_capacity, max_support, engine_power_max, engine_power_nominal, engine_torque)
VALUES
    ('Brand1', 'Model1', '123ABC', 2020, 'EBIKE', 'Electric', 'MEDIUM', 1200, 'Shimano', 500, 5, 250, 200, 40),
    ('Brand2', 'Model2', '456DEF', 2019, 'SCOOTER', 'Gasoline', 'LARGE', 3000, 'SRAM', 400, 4, 300, 250, 50),
    ('Brand3', 'Model3', '789GHI', 2021, 'EBIKE', 'Manual', 'SMALL', 800, 'Campagnolo', 600, 6, 200, 150, 35),
    ('Brand4', 'Model4', '101JKL', 2018, 'SCOOTER', 'Gasoline', 'MEDIUM', 1500, 'Shimano', 450, 3, 350, 300, 60),
    ('Brand5', 'Model5', '112MNO', 2023, 'EBIKE', 'Electric', 'LARGE', 400, 'SRAM', 550, 5, 280, 230, 45),
    ('Brand6', 'Model6', '131PQR', 2022, 'SCOOTER', 'Electric', 'MEDIUM', 600, 'Shimano', 500, 4, 320, 270, 55);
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