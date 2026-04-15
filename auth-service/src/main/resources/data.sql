INSERT INTO roles (name) VALUES ('ADMIN');
INSERT INTO roles (name) VALUES ('GUEST');
INSERT INTO roles (name) VALUES ('GUIDE');

INSERT INTO users (username, email, password, api_key, enabled) VALUES
    ('admin', 'admin@eco-tourism.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'daed94772d0c7ff44878246e66f4d26f087dd12cf0b11c1d5c04628e433f9495', TRUE);

INSERT INTO user_roles(user_id, role_id)
SELECT u.id, r.id FROM users u, roles r WHERE u.username = 'admin' AND r.name = 'ADMIN';
