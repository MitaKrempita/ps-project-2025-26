DROP TABLE IF EXISTS unit_facilities CASCADE ;
DROP TABLE IF EXISTS availability_calendar CASCADE;
DROP TABLE IF EXISTS price_tiers CASCADE;
DROP TABLE IF EXISTS units CASCADE;
DROP TABLE IF EXISTS addresses CASCADE;
DROP TABLE IF EXISTS facilities CASCADE;

CREATE TABLE addresses (
                           id BIGSERIAL PRIMARY KEY,
                           city VARCHAR(100) NOT NULL,
                           zip_code VARCHAR(20) NOT NULL,
                           street_address VARCHAR(255) NOT NULL
);

CREATE TABLE facilities (
                            id BIGSERIAL PRIMARY KEY,
                            name VARCHAR(100) NOT NULL,
                            extra_cost DOUBLE PRECISION DEFAULT 0.0
);

CREATE TABLE units (
                       id BIGSERIAL PRIMARY KEY,
                       name VARCHAR(100) NOT NULL,
                       unit_type VARCHAR(50) NOT NULL,
                       base_price DOUBLE PRECISION NOT NULL,
                       address_id BIGINT NOT NULL REFERENCES addresses(id)
);

CREATE TABLE unit_facilities (
                                 unit_id BIGINT NOT NULL REFERENCES units(id),
                                 facility_id BIGINT NOT NULL REFERENCES facilities(id),
                                 PRIMARY KEY (unit_id, facility_id)
);

CREATE TABLE price_tiers (
                             id BIGSERIAL PRIMARY KEY,
                             unit_id BIGINT NOT NULL REFERENCES units(id),
                             name VARCHAR(100) NOT NULL,
                             multiplier DOUBLE PRECISION NOT NULL,
                             start_date DATE NOT NULL,
                             end_date DATE NOT NULL
);

CREATE TABLE availability_calendar (
                                       id BIGSERIAL PRIMARY KEY,
                                       unit_id BIGINT NOT NULL REFERENCES units(id),
                                       blocked_date_start DATE NOT NULL,
                                       blocked_date_end DATE NOT NULL,
                                       reason VARCHAR(255)
);