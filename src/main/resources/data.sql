-- Insert sample data into the 'users' table
INSERT INTO users (name, email, phone_number, address, password, role)
VALUES
    ('John Doe', 'john.doe@example.com', '123-456-7890', '123 Main St', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'SUPERADMIN'),
    ('Jane Smith', 'jane.smith@example.com', '987-654-3210', '456 Oak St', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'ADMINISTRATOR'),
    ('Alice Johnson', 'alice.johnson@example.com', '555-123-4567', '789 Pine St', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 1', 'technician1@example.com', '555-000-0001', '1 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 2', 'technician2@example.com', '555-000-0002', '2 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 3', 'technician3@example.com', '555-000-0003', '3 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 4', 'technician4@example.com', '555-000-0004', '4 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 5', 'technician5@example.com', '555-000-0005', '5 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 6', 'technician6@example.com', '555-000-0006', '6 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 7', 'technician7@example.com', '555-000-0007', '7 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 8', 'technician8@example.com', '555-000-0008', '8 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 9', 'technician9@example.com', '555-000-0009', '9 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 10', 'technician10@example.com', '555-000-0010', '10 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 11', 'technician11@example.com', '555-000-0011', '11 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 12', 'technician12@example.com', '555-000-0012', '12 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 13', 'technician13@example.com', '555-000-0013', '13 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 14', 'technician14@example.com', '555-000-0014', '14 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 15', 'technician15@example.com', '555-000-0015', '15 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 16', 'technician16@example.com', '555-000-0016', '16 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 17', 'technician17@example.com', '555-000-0017', '17 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 18', 'technician18@example.com', '555-000-0018', '18 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 19', 'technician19@example.com', '555-000-0019', '19 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 20', 'technician20@example.com', '555-000-0020', '20 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 21', 'technician21@example.com', '555-000-0021', '21 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 22', 'technician22@example.com', '555-000-0022', '22 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 23', 'technician23@example.com', '555-000-0023', '23 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 24', 'technician24@example.com', '555-000-0024', '24 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Customer 25', 'customer25@example.com', '555-100-0025', '25 Customer Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'CUSTOMER'),
    ('Customer 26', 'customer26@example.com', '555-100-0026', '26 Customer Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'CUSTOMER'),
    ('Customer 27', 'customer27@example.com', '555-100-0027', '27 Customer Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'CUSTOMER'),
    ('Customer 28', 'customer28@example.com', '555-100-0028', '28 Customer Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'CUSTOMER'),
    ('Techyyy', 'technician45@example.com', '555-000-0045', '45 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),

    ('Bob Brown', 'bob.brown@example.com', '444-789-0123', '101 Birch St', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'CUSTOMER');

INSERT INTO vehicles (brand, model, vehicle_type, motor_type, bike_size, gear_type, battery_capacity, max_support, engine_power_max, engine_power_nominal, engine_torque, production_year, wheel_power_watt)
VALUES
    ('Brand1', 'Model1', 'EBIKE', 'Electric', 'MEDIUM', 'Shimano', 500, 5, 250, 200, 40, 2020, 300),
    ('Brand2', 'Model2', 'SCOOTER', 'Gasoline', 'LARGE', 'SRAM', 400, 4, 300, 250, 50, 2019, 400),
    ('Brand3', 'Model3', 'EBIKE', 'Manual', 'SMALL', 'Campagnolo', 600, 6, 200, 150, 35, 2021, 250),
    ('Brand4', 'Model4', 'SCOOTER', 'Gasoline', 'MEDIUM', 'Shimano', 450, 3, 350, 300, 60, 2018, 450),
    ('Brand5', 'Model5', 'EBIKE', 'Electric', 'LARGE', 'SRAM', 550, 5, 280, 230, 45, 2023, 320),
    ('Brand6', 'Model6', 'SCOOTER', 'Electric', 'MEDIUM', 'Shimano', 500, 4, 320, 270, 55, 2022, 350),
    ('Brand7', 'Model7', 'SCOOTER', 'Electric', 'SMALL', 'Shimano', 500, 4, 320, 270, 55, 2024, 320),
    ('Brand8', 'Model8', 'EBIKE', 'Electric', 'LARGE', 'Buniya', 500, 4, 320, 270, 55, 2024, 380);

-- For Azure DB use SELECT TOP 1 ... instead of SELECT ... LIMIT 1
INSERT INTO uservehicles (user_id, vehicle_id, chassis_number, mileage)
VALUES
    (
        (SELECT user_id FROM users WHERE email = 'john.doe@example.com' LIMIT 1),
        (SELECT vehicle_id FROM vehicles WHERE brand = 'Brand1' LIMIT 1),
        'JD-009', 1200
    ),
    (
        (SELECT user_id FROM users WHERE email = 'jane.smith@example.com' LIMIT 1),
        (SELECT vehicle_id FROM vehicles WHERE brand = 'Brand2' LIMIT 1),
        'JS002', 850
    ),
    (
        (SELECT user_id FROM users WHERE email = 'alice.johnson@example.com' LIMIT 1),
        (SELECT vehicle_id FROM vehicles WHERE brand = 'Brand3' LIMIT 1),
        'AJ003', 950
    ),
    (
        (SELECT user_id FROM users WHERE email = 'bob.brown@example.com' LIMIT 1),
        (SELECT vehicle_id FROM vehicles WHERE brand = 'Brand4' LIMIT 1),
        'BB004', 1330
    ),
    (
        (SELECT user_id FROM users WHERE email = 'bob.brown@example.com' LIMIT 1),
        (SELECT vehicle_id FROM vehicles WHERE brand = 'Brand8' LIMIT 1),
        'XX004', 130
    ),
    (
        (SELECT user_id FROM users WHERE email = 'john.doe@example.com' LIMIT 1),
        (SELECT vehicle_id FROM vehicles WHERE brand = 'Brand5' LIMIT 1),
        'JD005', 2200
    ),
    (
        (SELECT user_id FROM users WHERE email = 'jane.smith@example.com' LIMIT 1),
        (SELECT vehicle_id FROM vehicles WHERE brand = 'Brand6' LIMIT 1),
        'JS006', 1700
    ),
    (
        (SELECT user_id FROM users WHERE email = 'alice.johnson@example.com' LIMIT 1),
        (SELECT vehicle_id FROM vehicles WHERE brand = 'Brand7' LIMIT 1),
        'AJ007', 1050
    );
-- 3) USERVEHICLES  ←── must come *before* TESTS
--INSERT INTO uservehicles (
--    uservehicle_id, user_id, vehicle_id, mileage, chassis_number
--) VALUES
--    (30, 1, 1, 1234, 'SN-0001');
-- add more mappings as needed, just keep IDs unique

-- 4) TESTBENCHES  ←── define each PK exactly once
-- For Azure DB:
--SET IDENTITY_INSERT testbenchs ON;
INSERT INTO testbenchs (
    testbench_id, user_id, location, status
) VALUES
      -- your large city list
      (1000, Null,      'Berlin',    'PENDING'),
      (2000, NULL,   'Munich',    'PENDING'),
      (3000, NULL,   'Hamburg',   'PENDING'),
      (4000, NULL,   'Cologne',   'PENDING'),
      (5000, NULL,   'Frankfurt', 'PENDING'),
      (6000, NULL,   'Stuttgart', 'PENDING'),
      (7000, NULL,   'Leipzig',   'PENDING'),
      (8000, NULL,   'Dresden',   'PENDING'),
      (9000, NULL,   'Nuremberg', 'PENDING'),
      (10000,NULL,   'Bremen',    'PENDING');
--SET IDENTITY_INSERT testbenchs OFF;

-- 5) TESTS  ←── now include the non-null uservehicle_id
INSERT INTO tests (
     testbench_id, uservehicle_id,
     end_timestamp, start_timestamp,
     external_test_id, status, test_type
 ) VALUES
       ( 1000, 1,
        '2025-04-29 18:34:23.340629',
        '2025-04-29 18:33:37.864718',
        'f77b259e-012e-49e9-af04-311d8737cb6e',
        'COMPLETED','STRESS'
       ),
       ( 1000, 1,
        '2025-04-29 18:35:11.661314',
        '2025-04-29 18:33:40.773090',
        '767341c1-86c1-4a73-b607-209eb6a753ef',
        'COMPLETED','STRESS'
       );
