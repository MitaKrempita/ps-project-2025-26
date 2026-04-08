INSERT INTO adventure_category (name, description) VALUES ('Planinarenje', 'Pesacke ture po planinama.');
INSERT INTO adventure_category (name, description) VALUES ('Vodeni sportovi', 'Aktivnosti na rekama i jezerima.');
INSERT INTO adventure_category (name, description) VALUES ('Putovanja', 'Visednevni putevi u razne drzave.');
INSERT INTO adventure_category (name, description) VALUES ('Zimski sportovi', 'Skijanje i snowboarding po snegu.');
INSERT INTO adventure_category (name, description) VALUES ('Izleti', 'Jednodnevne ture.');

INSERT INTO adventure (title, description, difficulty_level, base_price, category_id) VALUES ('Put za grad Killarney u Irskoj', 'Sedmodnevni put za Killarney u Irskoj.', 'MEDIUM', 500.0, 3);
INSERT INTO adventure (title, description, difficulty_level, base_price, category_id) VALUES ('Put za grad Chongqing u Kini', 'Desetodnevni put u kineski grad Chongqing.', 'HARD', 999.99, 3);
INSERT INTO adventure (title, description, difficulty_level, base_price, category_id) VALUES ('Izlet u Temisvar u Rumuniji', 'Jednodnevni put do Temisvara.', 'EASY', 250.0, 5);
INSERT INTO adventure (title, description, difficulty_level, base_price, category_id) VALUES ('Put za grad Crema u Italiji', 'Put za mesto gde je sniman film Call Me By Your Name.', 'EASY', 200.0, 3);
INSERT INTO adventure (title, description, difficulty_level, base_price, category_id) VALUES ('Planinarenje po planini Jastrebac', 'Penjanje na planinu Jastrebac u blizini Krusevca.', 'MEDIUM', 50.0, 1);

INSERT INTO adventure_review (rating, comment, created_at, adventure_id) VALUES (4, 'Neverovatan grad, vodic je bio sjajan!', CURRENT_TIMESTAMP, 1);
INSERT INTO adventure_review (rating, comment, created_at, adventure_id) VALUES (5, 'Odlicna hrana!', CURRENT_TIMESTAMP, 1);
INSERT INTO adventure_review (rating, comment, created_at, adventure_id) VALUES (4, 'Malo naporno ali se isplatilo, duga cekanja na granici.', CURRENT_TIMESTAMP, 2);
INSERT INTO adventure_review (rating, comment, created_at, adventure_id) VALUES (5, 'Odlicna organizacija, kao u filmu!', CURRENT_TIMESTAMP, 3);
INSERT INTO adventure_review (rating, comment, created_at, adventure_id) VALUES (3, 'Prelepa planina.', CURRENT_TIMESTAMP, 4);
INSERT INTO adventure_review (rating, comment, created_at, adventure_id) VALUES (4, 'Vrlo opustajuce, poprilicno hladno.', CURRENT_TIMESTAMP, 5);

INSERT INTO gear_requirement (item_name, is_mandatory, adventure_id) VALUES ('Viza za irsku', TRUE, 5);
INSERT INTO gear_requirement (item_name, is_mandatory, adventure_id) VALUES ('Dobra obuca', TRUE, 4);
INSERT INTO gear_requirement (item_name, is_mandatory, adventure_id) VALUES ('Dvogled', FALSE, 4);

INSERT INTO time_slot (start_time, end_time, max_participants, current_occupancy, adventure_id) VALUES ('2025-06-15 08:00:00', '2025-06-15 16:00:00', 10, 2, 1);
INSERT INTO time_slot (start_time, end_time, max_participants, current_occupancy, adventure_id) VALUES ('2025-07-10 10:00:00', '2025-07-10 14:00:00', 6, 0, 2);
INSERT INTO time_slot (start_time, end_time, max_participants, current_occupancy, adventure_id) VALUES ('2025-08-20 09:00:00', '2025-08-20 18:00:00', 5, 5, 3);
INSERT INTO time_slot (start_time, end_time, max_participants, current_occupancy, adventure_id) VALUES ('2025-12-25 18:00:00', '2025-12-25 22:00:00', 20, 10, 4);
INSERT INTO time_slot (start_time, end_time, max_participants, current_occupancy, adventure_id) VALUES ('2025-05-01 07:00:00', '2025-05-01 11:00:00', 15, 3, 5);