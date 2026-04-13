INSERT INTO roles (name) VALUES ('ADMIN') ON CONFLICT (name) DO NOTHING;
INSERT INTO roles (name) VALUES ('GUEST') ON CONFLICT (name) DO NOTHING;
INSERT INTO roles (name) VALUES ('GUIDE') ON CONFLICT (name) DO NOTHING;

INSERT INTO users (username, email, password, api_key, enabled) VALUES
    ('admin', 'admin@eco-tourism.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'fa0cacfe1122ac62b0f70e4db95790326bae5a5c38924f315282cc4fd55b4986', TRUE)
ON CONFLICT (username) DO NOTHING;

INSERT INTO user_roles(user_id, role_id)
SELECT u.id, r.id FROM users u, roles r WHERE u.username = 'admin' AND r.name = 'ADMIN'
ON CONFLICT DO NOTHING;