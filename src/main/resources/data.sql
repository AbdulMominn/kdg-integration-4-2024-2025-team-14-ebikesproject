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
    ('Technician 25', 'technician25@example.com', '555-000-0025', '25 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 26', 'technician26@example.com', '555-000-0026', '26 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician' ||
     ' 27', 'technician27@example.com', '555-000-0027', '27 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 28', 'technician28@example.com', '555-000-0028', '28 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 29', 'technician29@example.com', '555-000-0029', '29 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 30', 'technician30@example.com', '555-000-0030', '30 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 31', 'technician31@example.com', '555-000-0031', '31 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 32', 'technician32@example.com', '555-000-0032', '32 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 33', 'technician33@example.com', '555-000-0033', '33 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 34', 'technician34@example.com', '555-000-0034', '34 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 35', 'technician35@example.com', '555-000-0035', '35 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 36', 'technician36@example.com', '555-000-0036', '36 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 37', 'technician37@example.com', '555-000-0037', '37 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 38', 'technician38@example.com', '555-000-0038', '38 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 39', 'technician39@example.com', '555-000-0039', '39 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 40', 'technician40@example.com', '555-000-0040', '40 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 41', 'technician41@example.com', '555-000-0041', '41 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 42', 'technician42@example.com', '555-000-0042', '42 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 43', 'technician43@example.com', '555-000-0043', '43 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 44', 'technician44@example.com', '555-000-0044', '44 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Techyyy', 'technician45@example.com', '555-000-0045', '45 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 46', 'technician46@example.com', '555-000-0046', '46 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 47', 'technician47@example.com', '555-000-0047', '47 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 48', 'technician48@example.com', '555-000-0048', '48 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 49', 'technician49@example.com', '555-000-0049', '49 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),
    ('Technician 50', 'technician50@example.com', '555-000-0050', '50 Tech Lane', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'TECHNICIAN'),

    ('Bob Brown', 'bob.brown@example.com', '444-789-0123', '101 Birch St', '$2a$10$p2XmdhDI32I4MnwZs56YN.bGAD1oYxGkHkDQyoHJ0hHqN4Uq/xWcW', 'CUSTOMER');

INSERT INTO vehicles (brand, model, vehicle_type, motor_type, bike_size, gear_type, battery_capacity, max_support, engine_power_max, engine_power_nominal, engine_torque ,production_year)
VALUES
    ('Brand1', 'Model1' , 'EBIKE', 'Electric', 'MEDIUM',  'Shimano', 500, 5, 250, 200, 40,2020),
    ('Brand2', 'Model2',   'SCOOTER', 'Gasoline', 'LARGE',  'SRAM', 400, 4, 300, 250, 50,2019),
    ('Brand3', 'Model3',   'EBIKE', 'Manual', 'SMALL',  'Campagnolo', 600, 6, 200, 150, 35,2021),
    ('Brand4', 'Model4', 'SCOOTER', 'Gasoline', 'MEDIUM',  'Shimano', 450, 3, 350, 300, 60,  2018),
    ('Brand5', 'Model5', 'EBIKE', 'Electric', 'LARGE', 'SRAM', 550, 5, 280, 230, 45,  2023),
    ('Brand6', 'Model6', 'SCOOTER', 'Electric', 'MEDIUM',  'Shimano', 500, 4, 320, 270, 55,  2022),
    ('Brand7', 'Model7', 'SCOOTER', 'Electric', 'SMALL',  'Shimano', 500, 4, 320, 270, 55,  2024),
    ('Brand8', 'Model8', 'EBIKE', 'Electric', 'LARGE',  'Buniya', 500, 4, 320, 270, 55,  2024);;;;

INSERT INTO uservehicles (user_id, vehicle_id, chassis_number, mileage)
VALUES
    (
        (SELECT user_id FROM users WHERE email = 'john.doe@example.com'),
        (SELECT vehicle_id FROM vehicles WHERE brand = 'Brand1'),
        'JD-001', 1200
    ),
    (
        (SELECT user_id FROM users WHERE email = 'jane.smith@example.com'),
        (SELECT vehicle_id FROM vehicles WHERE brand = 'Brand2'),
        'JS-002', 850
    ),
    (
        (SELECT user_id FROM users WHERE email = 'alice.johnson@example.com'),
        (SELECT vehicle_id FROM vehicles WHERE brand = 'Brand3'),
        'AJ003', 950
    ),
    (
        (SELECT user_id FROM users WHERE email = 'bob.brown@example.com'),
        (SELECT vehicle_id FROM vehicles WHERE brand = 'Brand4'),
        'BB004', 1330
    ),
    (
        (SELECT user_id FROM users WHERE email = 'bob.brown@example.com'),
        (SELECT vehicle_id FROM vehicles WHERE brand = 'Brand8'),
        'XX004', 130
    ),
    (
        (SELECT user_id FROM users WHERE email = 'john.doe@example.com'),
        (SELECT vehicle_id FROM vehicles WHERE brand = 'Brand5'),
        'JD005', 2200
    ),
    (
        (SELECT user_id FROM users WHERE email = 'jane.smith@example.com'),
        (SELECT vehicle_id FROM vehicles WHERE brand = 'Brand6'),
        'JS006', 1700
    ),
    (
        (SELECT user_id FROM users WHERE email = 'alice.johnson@example.com'),
        (SELECT vehicle_id FROM vehicles WHERE brand = 'Brand7'),
        'AJ007', 1050
    );


-- INSERT INTO uservehicles (user_id, vehicle_id)
-- VALUES
--     (
--         (SELECT users.user_id FROM users WHERE email = 'bob.brown@example.com'),
--         (SELECT vehicles.vehicle_id FROM vehicles WHERE chassis_number = '13KKL')
--     );
-- INSERT INTO uservehicles (user_id, vehicle_id)
-- VALUES
--     (
--         (SELECT users.user_id FROM users WHERE email = 'john.doe@example.com'),
--         (SELECT vehicles.vehicle_id FROM vehicles WHERE chassis_number = '123ABC')
--     ),
--     (
--         (SELECT users.user_id FROM users WHERE email = 'jane.smith@example.com'),
--         (SELECT vehicles.vehicle_id FROM vehicles WHERE chassis_number = '456DEF')
--     ),
--     (
--         (SELECT users.user_id FROM users WHERE email = 'alice.johnson@example.com'),
--         (SELECT vehicles.vehicle_id FROM vehicles WHERE chassis_number = '789GHI')
--     ),
--     (
--         (SELECT users.user_id FROM users WHERE email = 'bob.brown@example.com'),
--         (SELECT vehicles.vehicle_id FROM vehicles WHERE chassis_number = '101JKL')
--     ),
--     (
--         (SELECT users.user_id FROM users WHERE email = 'john.doe@example.com'),
--         (SELECT vehicles.vehicle_id FROM vehicles WHERE chassis_number = '112MNO')
--     ),
--     (
--         (SELECT users.user_id FROM users WHERE email = 'jane.smith@example.com'),
--         (SELECT vehicles.vehicle_id FROM vehicles WHERE chassis_number = '131PQR')
--     );

INSERT INTO testbenchs (testbench_id, user_id, location, status)
VALUES
    (1000, 3, 'Berlin',  'PENDING'),
    (2000, NULL, 'Munich',  'PENDING'),
    (3000, NULL, 'Hamburg',  'PENDING'),
    (4000, NULL, 'Cologne',  'PENDING'),
    (5000, NULL, 'Frankfurt',  'PENDING'),
    (6000, NULL, 'Stuttgart',  'PENDING'),
    (7000, NULL, 'Leipzig',  'PENDING'),
    (8000, NULL, 'Dresden',  'PENDING'),
    (9000, NULL, 'Nuremberg',  'PENDING'),
    (10000, NULL, 'Bremen',  'PENDING');

/*Huzaifa*/
INSERT INTO testbenchs (testbench_id, user_id, location, status)
VALUES (1, 2, 'Berlin', 'PENDING');

INSERT INTO tests (test_id,testbench_id,end_timestamp, start_timestamp, external_test_id, status, test_type)
VALUES (1, 1,'2025-04-29 18:34:23.340629', '2025-04-29 18:33:37.864718',  'f77b259e-012e-49e9-af04-311d8737cb6e', 'COMPLETED', 'STRESS');

INSERT INTO tests (test_id,testbench_id, end_timestamp, start_timestamp, external_test_id, status, test_type)
VALUES (2, 1,'2025-04-29 18:35:11.661314', '2025-04-29 18:33:40.773090', '767341c1-86c1-4a73-b607-209eb6a753ef', 'COMPLETED', 'STRESS');
