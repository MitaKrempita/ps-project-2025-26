INSERT INTO addresses (city, zip_code, street_address) VALUES
                                                           ('Belgrade', '11000', 'Knez Mihailova 10'),
                                                           ('Novi Sad', '21000', 'Bulevar Oslobodjenja 5'),
                                                           ('Zlatibor', '31315', 'Partizanske vode bb'),
                                                           ('Kopaonik', '36354', 'Sunčana dolina 1'),
                                                           ('Tara', '31315', 'Kaluđerske bare bb');

INSERT INTO facilities (name, extra_cost) VALUES
                                              ('Private Pool', 50.0),
                                              ('WiFi', 0.0),
                                              ('Parking', 10.0),
                                              ('Breakfast Included', 15.0),
                                              ('Fireplace', 0.0);

INSERT INTO units (name, unit_type, base_price, address_id) VALUES
                                                                ('Forest Cabin 1', 'CABIN', 100.0, 3),
                                                                ('Mountain Tent', 'TENT', 40.0, 4),
                                                                ('Riverside Cabin', 'CABIN', 120.0, 5),
                                                                ('City Apartment', 'APARTMENT', 80.0, 1),
                                                                ('Novi Sad Loft', 'APARTMENT', 75.0, 2);

INSERT INTO unit_facilities (unit_id, facility_id) VALUES
                                                       (1, 2), (1, 5),
                                                       (2, 2),
                                                       (3, 1), (3, 2), (3, 3),
                                                       (4, 2), (4, 3),
                                                       (5, 2), (5, 4);

INSERT INTO price_tiers (unit_id, name, multiplier, start_date, end_date) VALUES
                                                                              (1, 'Summer Peak', 1.5, '2025-07-01', '2025-08-31'),
                                                                              (1, 'Winter Off-Season', 0.8, '2025-11-01', '2026-02-28'),
                                                                              (2, 'Summer Peak', 1.4, '2025-07-01', '2025-08-31'),
                                                                              (3, 'Holiday Season', 1.6, '2025-12-20', '2026-01-05'),
                                                                              (4, 'New Year', 1.3, '2025-12-28', '2026-01-03');

INSERT INTO availability_calendar (unit_id, blocked_date_start, blocked_date_end, reason) VALUES
                                                                                              (1, '2025-07-10', '2025-07-15', 'Booked'),
                                                                                              (2, '2025-08-01', '2025-08-07', 'Booked'),
                                                                                              (3, '2025-12-24', '2025-12-27', 'Maintenance'),
                                                                                              (4, '2025-09-01', '2025-09-05', 'Booked'),
                                                                                              (5, '2025-10-15', '2025-10-20', 'Private event');