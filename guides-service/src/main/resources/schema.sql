DROP TABLE IF EXISTS guide_languages;
DROP TABLE IF EXISTS certification;
DROP TABLE IF EXISTS guide;
DROP TABLE IF EXISTS language;

CREATE TABLE language(
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          language_name VARCHAR(100) NOT NULL,
                          language_code VARCHAR(10) NOT NULL
);

CREATE TABLE guide(
                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       first_name VARCHAR(255) NOT NULL,
                       last_name VARCHAR(255) NOT NULL,
                       bio VARCHAR(1000),
                       rating DOUBLE PRECISION
);

CREATE TABLE certification(
                               id BIGINT AUTO_INCREMENT PRIMARY KEY,
                               name VARCHAR(255) NOT NULL,
                               issuing_body VARCHAR(255),
                               expiry_date DATE,
                               guide_id BIGINT,
                               CONSTRAINT fk_certification_guide FOREIGN KEY (guide_id) REFERENCES guide(id)
);

CREATE TABLE guide_languages (
                                 guide_id BIGINT NOT NULL,
                                 language_id BIGINT NOT NULL,
                                 PRIMARY KEY (guide_id, language_id),
                                 CONSTRAINT fk_gl_guide FOREIGN KEY (guide_id) REFERENCES guide(id),
                                 CONSTRAINT fk_gl_language FOREIGN KEY (language_id) REFERENCES language(id)
);