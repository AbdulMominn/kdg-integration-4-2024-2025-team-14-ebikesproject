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

INSERT INTO vehicles (brand, model, vehicle_type, motor_type, bike_size, gear_type, battery_capacity, max_support, engine_power_max, engine_power_nominal, engine_torque ,production_year, wheel_power_watt)
VALUES
    ('Brand1', 'Model1' , 'EBIKE', 'Electric', 'MEDIUM',  'Shimano', 500, 5, 250, 200, 40,2020, 0),
    ('Brand2', 'Model2',   'SCOOTER', 'Gasoline', 'LARGE',  'SRAM', 400, 4, 300, 250, 50,2019, 0),
    ('Brand3', 'Model3',   'EBIKE', 'Manual', 'SMALL',  'Campagnolo', 600, 6, 200, 150, 35,2021, 0),
    ('Brand4', 'Model4', 'SCOOTER', 'Gasoline', 'MEDIUM',  'Shimano', 450, 3, 350, 300, 60,  2018, 0),
    ('Brand5', 'Model5', 'EBIKE', 'Electric', 'LARGE', 'SRAM', 550, 5, 280, 230, 45,  2023, 0),
    ('Brand6', 'Model6', 'SCOOTER', 'Electric', 'MEDIUM',  'Shimano', 500, 4, 320, 270, 55,  2022, 0),
    ('Brand7', 'Model7', 'SCOOTER', 'Electric', 'SMALL',  'Shimano', 500, 4, 320, 270, 55,  2024, 0),
    ('Brand8', 'Model8', 'EBIKE', 'Electric', 'LARGE',  'Buniya', 500, 4, 320, 270, 55,  2024, 0);

INSERT INTO uservehicles (user_id, vehicle_id, chassis_number, mileage)
VALUES
    (
        (SELECT user_id FROM users WHERE email = 'john.doe@example.com' LIMIT 1),
        (SELECT vehicle_id FROM vehicles WHERE brand = 'Brand1' LIMIT 1),
        'JD-001', 1200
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
INSERT INTO testbenchs (
    testbench_id, user_id, location, status
) VALUES
      -- Huzaifa’s
      (1,    2,      'Berlin',    'PENDING'),
      -- your large city list
      (1000, 3,      'Berlin',    'PENDING'),
      (2000, NULL,   'Munich',    'PENDING'),
      (3000, NULL,   'Hamburg',   'PENDING'),
      (4000, NULL,   'Cologne',   'PENDING'),
      (5000, NULL,   'Frankfurt', 'PENDING'),
      (6000, NULL,   'Stuttgart', 'PENDING'),
      (7000, NULL,   'Leipzig',   'PENDING'),
      (8000, NULL,   'Dresden',   'PENDING'),
      (9000, NULL,   'Nuremberg', 'PENDING'),
      (10000,NULL,   'Bremen',    'PENDING');

-- 5) TESTS  ←── now include the non-null uservehicle_id
-- INSERT INTO tests (
--     test_id, testbench_id, uservehicle_id,
--     end_timestamp, start_timestamp,
--     external_test_id, status, test_type
-- ) VALUES
--       (1, 1, 1,
--        '2025-04-29 18:34:23.340629',
--        '2025-04-29 18:33:37.864718',
--        'f77b259e-012e-49e9-af04-311d8737cb6e',
--        'COMPLETED','STRESS'
--       ),
--       (2, 1, 1,
--        '2025-04-29 18:35:11.661314',
--        '2025-04-29 18:33:40.773090',
--        '767341c1-86c1-4a73-b607-209eb6a753ef',
--        'COMPLETED','STRESS'
--       );

INSERT INTO public.tests (test_id, testbench_id, uservehicle_id, end_timestamp, start_timestamp, external_test_id, status, test_type) VALUES (1, 1000, 4, '2025-05-06 20:24:05.697277', '2025-05-06 20:23:10.196796', 'ed348d6f-e248-4842-b0c4-419cc5ebf192', 'COMPLETED', 'EFFICIENCY');
INSERT INTO public.tests (test_id, testbench_id, uservehicle_id, end_timestamp, start_timestamp, external_test_id, status, test_type) VALUES (2, 1000, 4, '2025-05-06 20:25:12.919543', '2025-05-06 20:24:47.638528', '4cadeea3-563e-4b28-802a-3664186a93fc', 'COMPLETED', 'STRESS');
INSERT INTO public.tests (test_id, testbench_id, uservehicle_id, end_timestamp, start_timestamp, external_test_id, status, test_type) VALUES (3, 1000, 5, '2025-05-06 20:29:39.522076', '2025-05-06 20:27:57.890218', '5cdff235-4b3b-43aa-9c8e-bd78a8cef90f', 'COMPLETED', 'EFFICIENCY');


INSERT INTO public.testreports (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadance_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_power, loadcelln, rol_hz, roll_torque, status_plug, test_id, testreport_id, torque_crank_nm, vertical_inclination, wheel_power_watt, timestamp) VALUES (4, 40.031254, 14, 59, 40, 24.825733, 69, 0, 240, 1007, 50.343483, 32, 75, 2177.9556, 60, false, 1, 1, 1.5733218, -3.2763376, 120, '2025-05-06 18:22:52.611000');
INSERT INTO public.testreports (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadance_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_power, loadcelln, rol_hz, roll_torque, status_plug, test_id, testreport_id, torque_crank_nm, vertical_inclination, wheel_power_watt, timestamp) VALUES (4, 40.031254, 19, 61, 41, 22.49662, 92, 0, 240, 1387, 50.19757, 32, 75, 3669.9148, 60, false, 1, 2, 1.0375891, -1.9806089, 120, '2025-05-06 18:22:52.611000');
INSERT INTO public.testreports (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadance_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_power, loadcelln, rol_hz, roll_torque, status_plug, test_id, testreport_id, torque_crank_nm, vertical_inclination, wheel_power_watt, timestamp) VALUES (4, 40.026443, 16, 73, 15, 24.906307, 88, 0, 240, 1467, 50.221268, 32, 75, 2826.9138, 60, false, 1, 3, 1.0934522, 1.111206, 120, '2025-05-06 18:22:52.611000');
INSERT INTO public.testreports (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadance_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_power, loadcelln, rol_hz, roll_torque, status_plug, test_id, testreport_id, torque_crank_nm, vertical_inclination, wheel_power_watt, timestamp) VALUES (4, 40.017406, 19, 64, 7, 21.45864, 57, 0, 240, 1339, 50.801605, 32, 75, 2569.146, 60, false, 1, 4, 1.953903, 0.20352364, 120, '2025-05-06 18:22:53.611000');
INSERT INTO public.testreports (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadance_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_power, loadcelln, rol_hz, roll_torque, status_plug, test_id, testreport_id, torque_crank_nm, vertical_inclination, wheel_power_watt, timestamp) VALUES (4, 40.017406, 18, 68, 32, 20.402931, 60, 0, 240, 1035, 50.26797, 32, 75, 3358.0261, 60, false, 1, 5, 1.9464362, -2.9528103, 120, '2025-05-06 18:22:53.611000');
INSERT INTO public.testreports (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadance_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_power, loadcelln, rol_hz, roll_torque, status_plug, test_id, testreport_id, torque_crank_nm, vertical_inclination, wheel_power_watt, timestamp) VALUES (4, 40.017406, 16, 65, 36, 20.276701, 95, 0, 240, 1398, 50.080975, 32, 75, 2596.8374, 60, false, 1, 6, 1.2228937, -3.1573734, 120, '2025-05-06 18:22:53.611000');
INSERT INTO public.testreports (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadance_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_power, loadcelln, rol_hz, roll_torque, status_plug, test_id, testreport_id, torque_crank_nm, vertical_inclination, wheel_power_watt, timestamp) VALUES (4, 40.017406, 18, 58, 25, 20.527859, 63, 0, 240, 1409, 50.58014, 32, 75, 2058.5127, 60, false, 1, 7, 1.218116, -3.742958, 120, '2025-05-06 18:22:54.611000');
INSERT INTO public.testreports (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadance_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_power, loadcelln, rol_hz, roll_torque, status_plug, test_id, testreport_id, torque_crank_nm, vertical_inclination, wheel_power_watt, timestamp) VALUES (4, 40.00884, 14, 71, 35, 20.383709, 91, 0, 240, 1043, 50.23721, 32, 75, 2927.3071, 60, false, 1, 8, 1.4845123, -7.55392, 120, '2025-05-06 18:22:54.611000');
INSERT INTO public.testreports (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadance_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_power, loadcelln, rol_hz, roll_torque, status_plug, test_id, testreport_id, torque_crank_nm, vertical_inclination, wheel_power_watt, timestamp) VALUES (4, 40.00016, 17, 74, 14, 23.657078, 76, 0, 240, 1494, 50.30159, 32, 75, 3841.4958, 60, false, 1, 9, 1.9530699, 7.706276, 120, '2025-05-06 18:22:54.611000');
INSERT INTO public.testreports (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadance_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_power, loadcelln, rol_hz, roll_torque, status_plug, test_id, testreport_id, torque_crank_nm, vertical_inclination, wheel_power_watt, timestamp) VALUES (4, 39.998882, 18, 55, 10, 24.29682, 98, 0, 240, 1381, 50.046074, 32, 75, 2974.5483, 60, false, 1, 10, 1.2066622, -6.0411654, 120, '2025-05-06 18:22:55.611000');
INSERT INTO public.testreports (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadance_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_power, loadcelln, rol_hz, roll_torque, status_plug, test_id, testreport_id, torque_crank_nm, vertical_inclination, wheel_power_watt, timestamp) VALUES (4, 39.998882, 18, 70, 8, 22.983946, 90, 0, 240, 1308, 50.339108, 32, 75, 3180.5947, 60, false, 1, 11, 1.7297586, 5.735465, 120, '2025-05-06 18:22:55.611000');
INSERT INTO public.testreports (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadance_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_power, loadcelln, rol_hz, roll_torque, status_plug, test_id, testreport_id, torque_crank_nm, vertical_inclination, wheel_power_watt, timestamp) VALUES (4, 39.989746, 19, 71, 1, 20.296017, 65, 0, 240, 1310, 50.11789, 32, 75, 3453.375, 60, false, 1, 12, 1.976608, 0.9755173, 120, '2025-05-06 18:22:55.611000');
INSERT INTO public.testreports (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadance_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_power, loadcelln, rol_hz, roll_torque, status_plug, test_id, testreport_id, torque_crank_nm, vertical_inclination, wheel_power_watt, timestamp) VALUES (4, 39.985924, 17, 59, 37, 21.41981, 89, 0, 240, 1395, 50.855247, 32, 75, 3138.2466, 60, false, 1, 13, 1.1981504, 8.655235, 120, '2025-05-06 18:22:56.611000');
INSERT INTO public.testreports (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadance_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_power, loadcelln, rol_hz, roll_torque, status_plug, test_id, testreport_id, torque_crank_nm, vertical_inclination, wheel_power_watt, timestamp) VALUES (4, 39.96003, 17, 66, 24, 22.54811, 85, 0, 240, 1454, 50.13181, 32, 75, 2037.7191, 60, false, 1, 186, 1.316331, -3.3008218, 120, '2025-05-06 18:22:58.611000');
INSERT INTO public.testreports (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadance_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_power, loadcelln, rol_hz, roll_torque, status_plug, test_id, testreport_id, torque_crank_nm, vertical_inclination, wheel_power_watt, timestamp) VALUES (4, 39.96003, 17, 58, 0, 24.888315, 83, 0, 240, 1174, 50.45031, 32, 75, 3415.34, 60, false, 2, 187, 1.2487915, -3.3564878, 120, '2025-05-06 18:22:59.611000');
INSERT INTO public.testreports (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadance_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_power, loadcelln, rol_hz, roll_torque, status_plug, test_id, testreport_id, torque_crank_nm, vertical_inclination, wheel_power_watt, timestamp) VALUES (4, 39.953136, 18, 72, 3, 20.01225, 93, 0, 240, 1413, 50.17148, 32, 75, 2115.7478, 60, false, 2, 188, 1.9064784, -7.964313, 120, '2025-05-06 18:22:59.611000');
INSERT INTO public.testreports (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadance_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_power, loadcelln, rol_hz, roll_torque, status_plug, test_id, testreport_id, torque_crank_nm, vertical_inclination, wheel_power_watt, timestamp) VALUES (4, 39.953136, 19, 72, 17, 24.818045, 71, 0, 240, 1323, 50.700108, 32, 75, 3354.334, 60, false, 3, 189, 1.3037252, 4.115139, 120, '2025-05-06 18:22:59.611000');
