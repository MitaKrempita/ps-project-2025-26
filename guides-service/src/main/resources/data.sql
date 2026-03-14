INSERT INTO language (language_name, language_code) VALUES ('English', 'EN');
INSERT INTO language (language_name, language_code) VALUES ('Chinese', 'ZH');
INSERT INTO language (language_name, language_code) VALUES ('Romanian', 'RO');
INSERT INTO language (language_name, language_code) VALUES ('Italian', 'IT');
INSERT INTO language (language_name, language_code) VALUES ('Serbian', 'SR');
INSERT INTO language (language_name, language_code) VALUES ('French', 'FR');

INSERT INTO guide (first_name, last_name, bio, rating) VALUES ('Jamie', 'McGough', 'Local expert for Killarney National Park.', 4.9);
INSERT INTO guide (first_name, last_name, bio, rating) VALUES ('Mei', 'Ling', 'Specialist for Chongqing food culture.', 4.8);
INSERT INTO guide (first_name, last_name, bio, rating) VALUES ('David', 'Dracula', 'Expert in Romanian history, very old.', 4.7);
INSERT INTO guide (first_name, last_name, bio, rating) VALUES ('Giovanni', 'Giorgio ', 'Italian composer.', 5.0);
INSERT INTO guide (first_name, last_name, bio, rating) VALUES ('Bojana', 'Milosavljevic', 'Iskusni vodic za planinu Jastrebac i okolinu Krusevca.', 4.9);

INSERT INTO certification (name, issuing_body, expiry_date, guide_id) VALUES ('Wilderness First Aid', 'Irish Red Cross', '2026-12-31', 1);
INSERT INTO certification (name, issuing_body, expiry_date, guide_id) VALUES ('National Tourist Guide License', 'China National Tourism Admin', '2027-05-15', 2);
INSERT INTO certification (name, issuing_body, expiry_date, guide_id) VALUES ('EU Cultural Heritage Guide', 'European Heritage Agency', '2026-08-20', 3);
INSERT INTO certification (name, issuing_body, expiry_date, guide_id) VALUES ('Gorska Sluzba Spasavanja', 'GSS Srbija', '2028-10-10', 5);
INSERT INTO guide_languages (guide_id, language_id) VALUES (1, 1);

INSERT INTO certification (name, issuing_body, expiry_date, guide_id) VALUES ('National Tourist Guide License', 'Serbian National Tourism Admin', '2024-04-12', 5);

INSERT INTO guide_languages (guide_id, language_id) VALUES (2, 1);
INSERT INTO guide_languages (guide_id, language_id) VALUES (2, 2);

INSERT INTO guide_languages (guide_id, language_id) VALUES (3, 1);
INSERT INTO guide_languages (guide_id, language_id) VALUES (3, 3);

INSERT INTO guide_languages (guide_id, language_id) VALUES (4, 1);
INSERT INTO guide_languages (guide_id, language_id) VALUES (4, 4);

INSERT INTO guide_languages (guide_id, language_id) VALUES (5, 1);
INSERT INTO guide_languages (guide_id, language_id) VALUES (5, 5);
INSERT INTO guide_languages (guide_id, language_id) VALUES (5, 6);