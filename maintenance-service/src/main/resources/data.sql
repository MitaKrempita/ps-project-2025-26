INSERT INTO workers (first_name, last_name, specialty) VALUES
                                                           ('Marko', 'Markovic', 'Electrician'),
                                                           ('Ana', 'Jovic', 'Cleaner'),
                                                           ('Petar', 'Petrovic', 'Plumber'),
                                                           ('Jelena', 'Nikolic', 'Cleaner'),
                                                           ('Stefan', 'Stefanovic', 'Electrician');

INSERT INTO maintenance_tasks (task_name, estimated_duration_hours) VALUES
                                                                        ('General Cleaning', 3),
                                                                        ('AC Repair', 5),
                                                                        ('Plumbing Check', 2),
                                                                        ('Electrical Inspection', 4),
                                                                        ('Window Replacement', 6);

INSERT INTO work_orders (unit_id, worker_id, task_id, status, scheduled_for) VALUES
                                                                                 (1, 2, 1, 'PENDING', '2025-07-01 09:00:00'),
                                                                                 (2, 1, 2, 'IN_PROGRESS', '2025-07-02 10:00:00'),
                                                                                 (3, 3, 3, 'PENDING', '2025-07-03 08:00:00'),
                                                                                 (4, 4, 1, 'COMPLETED', '2025-06-15 09:00:00'),
                                                                                 (5, 5, 4, 'IN_PROGRESS', '2025-07-05 11:00:00');

INSERT INTO maintenance_logs (unit_id, task_description, worker_name, completed_at, notes) VALUES
                                                                                               (4, 'General Cleaning (estimated duration: 3h)', 'Jelena Nikolic', '2025-06-15 12:00:00', 'Completed via work order #4'),
                                                                                               (1, 'Electrical Inspection (estimated duration: 4h)', 'Marko Markovic', '2025-06-10 15:00:00', 'All systems checked'),
                                                                                               (2, 'Plumbing Check (estimated duration: 2h)', 'Petar Petrovic', '2025-06-05 11:00:00', 'Minor leak fixed');