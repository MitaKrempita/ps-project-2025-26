DROP TABLE IF EXISTS maintenance_logs CASCADE;
DROP TABLE IF EXISTS work_orders CASCADE;
DROP TABLE IF EXISTS maintenance_tasks CASCADE;
DROP TABLE IF EXISTS workers CASCADE;

CREATE TABLE workers (
                         id BIGSERIAL PRIMARY KEY,
                         first_name VARCHAR(100) NOT NULL,
                         last_name VARCHAR(100) NOT NULL,
                         specialty VARCHAR(100) NOT NULL
);

CREATE TABLE maintenance_tasks (
                                   id BIGSERIAL PRIMARY KEY,
                                   task_name VARCHAR(100) NOT NULL,
                                   estimated_duration_hours INTEGER NOT NULL
);

CREATE TABLE work_orders (
                             id BIGSERIAL PRIMARY KEY,
                             unit_id BIGINT NOT NULL,
                             worker_id BIGINT NOT NULL REFERENCES workers(id),
                             task_id BIGINT NOT NULL REFERENCES maintenance_tasks(id),
                             status VARCHAR(50) NOT NULL,
                             scheduled_for TIMESTAMP NOT NULL
);

CREATE TABLE maintenance_logs (
                                  id BIGSERIAL PRIMARY KEY,
                                  unit_id BIGINT NOT NULL,
                                  task_description VARCHAR(255) NOT NULL,
                                  worker_name VARCHAR(255) NOT NULL,
                                  completed_at TIMESTAMP NOT NULL,
                                  notes TEXT
);