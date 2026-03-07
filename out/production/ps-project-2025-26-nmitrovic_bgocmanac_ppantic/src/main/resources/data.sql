INSERT INTO guest_entity (id, first_name, last_name, email, telefon) VALUES
    (1, 'Marko', 'Markovic', 'marko@example.com', '+38160123456'),
    (2, 'Ana', 'Anjkovic', 'ana@example.com', '+38160654321');

INSERT INTO cancellation_policy_entity (id, policy_name, refund_percentage) VALUES
    (1, 'Free 48h', 99),
    (2, 'Standard 24h', 50);

INSERT INTO booking_entity_jpa (id, unit_id, guest_id, policy_id, start_date, end_date, total_price, status) VALUES
    (1, 101, 1, 1, '2026-03-20 14:00:00', '2026-03-23 11:00:00', 180.00, 'CONFIRMED'),
    (2, 102, 2, 2, '2026-04-02 14:00:00', '2026-04-05 11:00:00', 240.00, 'PENDING');
