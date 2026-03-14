DROP TABLE IF EXISTS time_slot;
DROP TABLE IF EXISTS gear_requirement;
DROP TABLE IF EXISTS adventure_review;
DROP TABLE IF EXISTS adventure;
DROP TABLE IF EXISTS adventure_category;

CREATE TABLE adventure_category(
                                    id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                    name VARCHAR(255) NOT NULL,
                                    description VARCHAR(1000)
);

CREATE TABLE adventure(
                           id BIGINT AUTO_INCREMENT PRIMARY KEY,
                           title VARCHAR(255) NOT NULL,
                           description VARCHAR(1000),
                           difficulty_level VARCHAR(50),
                           base_price DOUBLE PRECISION,
                           category_id BIGINT,
                           CONSTRAINT fk_adventure_category FOREIGN KEY (category_id) REFERENCES adventure_category(id)
);

CREATE TABLE adventure_review(
                                  id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                  rating INTEGER CHECK (rating >= 1 AND rating <= 5),
                                  comment VARCHAR(1000),
                                  created_at TIMESTAMP,
                                  adventure_id BIGINT,
                                  CONSTRAINT fk_review_adventure FOREIGN KEY (adventure_id) REFERENCES adventure(id)
);

CREATE TABLE gear_requirement(
                                  id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                  item_name VARCHAR(255) NOT NULL,
                                  is_mandatory BOOLEAN DEFAULT FALSE,
                                  adventure_id BIGINT,
                                  CONSTRAINT fk_gear_adventure FOREIGN KEY (adventure_id) REFERENCES adventure(id)
);

CREATE TABLE time_slot(
                           id BIGINT AUTO_INCREMENT PRIMARY KEY,
                           start_time TIMESTAMP,
                           end_time TIMESTAMP,
                           max_participants INTEGER,
                           current_occupancy INTEGER DEFAULT 0,
                           adventure_id BIGINT,
                           CONSTRAINT fk_timeslot_adventure FOREIGN KEY (adventure_id) REFERENCES adventure(id)
);