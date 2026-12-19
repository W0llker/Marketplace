--liquibase formatted sql

--changeset marketplace:seed-orders
-- 30 completed orders with feedbacks (orders 1-30)
-- Booster in each order has access to the service type via booster_access
INSERT INTO orders (id, create_order, status, user_id, booster_id, manager_id, amenities_id, price) VALUES
    (1,  '2026-01-01 10:00:00', 'COMPLETED', 1,  16, 26, 1,  1500.00),
    (2,  '2026-01-02 10:00:00', 'COMPLETED', 2,  17, 27, 2,  1300.00),
    (3,  '2026-01-03 10:00:00', 'COMPLETED', 3,  18, 28, 3,  800.00),
    (4,  '2026-01-04 10:00:00', 'COMPLETED', 4,  19, 29, 4,  600.00),
    (5,  '2026-01-05 10:00:00', 'COMPLETED', 5,  20, 26, 5,  1400.00),
    (6,  '2026-01-06 10:00:00', 'COMPLETED', 6,  21, 27, 6,  2500.00),
    (7,  '2026-01-07 10:00:00', 'COMPLETED', 7,  22, 28, 7,  2200.00),
    (8,  '2026-01-08 10:00:00', 'COMPLETED', 8,  23, 29, 8,  1200.00),
    (9,  '2026-01-09 10:00:00', 'COMPLETED', 9,  24, 26, 9,  1700.00),
    (10, '2026-01-10 10:00:00', 'COMPLETED', 10, 25, 27, 10, 2000.00),
    (11, '2026-01-11 10:00:00', 'COMPLETED', 11, 21, 28, 1,  1500.00),
    (12, '2026-01-12 10:00:00', 'COMPLETED', 12, 25, 29, 2,  1300.00),
    (13, '2026-01-13 10:00:00', 'COMPLETED', 13, 23, 26, 3,  800.00),
    (14, '2026-01-14 10:00:00', 'COMPLETED', 1,  18, 27, 4,  600.00),
    (15, '2026-01-15 10:00:00', 'COMPLETED', 2,  23, 28, 5,  1400.00),
    (16, '2026-01-16 10:00:00', 'COMPLETED', 3,  16, 29, 6,  2500.00),
    (17, '2026-01-17 10:00:00', 'COMPLETED', 4,  17, 26, 7,  2200.00),
    (18, '2026-01-18 10:00:00', 'COMPLETED', 5,  18, 27, 8,  1200.00),
    (19, '2026-01-19 10:00:00', 'COMPLETED', 6,  19, 28, 9,  1700.00),
    (20, '2026-01-20 10:00:00', 'COMPLETED', 7,  20, 29, 10, 2000.00),
    (21, '2026-01-21 10:00:00', 'COMPLETED', 8,  24, 26, 1,  1500.00),
    (22, '2026-01-22 10:00:00', 'COMPLETED', 9,  16, 27, 2,  1300.00),
    (23, '2026-01-23 10:00:00', 'COMPLETED', 10, 17, 28, 3,  800.00),
    (24, '2026-01-24 10:00:00', 'COMPLETED', 11, 19, 29, 4,  600.00),
    (25, '2026-01-25 10:00:00', 'COMPLETED', 12, 25, 26, 5,  1400.00),
    (26, '2026-01-26 10:00:00', 'COMPLETED', 13, 21, 27, 6,  2500.00),
    (27, '2026-01-27 10:00:00', 'COMPLETED', 1,  22, 28, 7,  2200.00),
    (28, '2026-01-28 10:00:00', 'COMPLETED', 2,  23, 29, 8,  1200.00),
    (29, '2026-01-29 10:00:00', 'COMPLETED', 3,  24, 26, 9,  1700.00),
    (30, '2026-01-30 10:00:00', 'COMPLETED', 4,  25, 27, 10, 2000.00);

-- Orders in other statuses (31-36)
INSERT INTO orders (id, create_order, status, user_id, booster_id, manager_id, amenities_id, price) VALUES
    (31, '2026-02-01 10:00:00', 'CREATED_NEW', 1, NULL, NULL, 1, 1500.00),
    (32, '2026-02-01 11:30:00', 'CREATED_NEW', 2, NULL, NULL, 6, 2500.00),
    (33, '2026-02-02 09:00:00', 'APPOINTED',   3, 18,   26,   3, 800.00),
    (34, '2026-02-02 12:00:00', 'APPOINTED',   4, 16,   27,   6, 2500.00),
    (35, '2026-02-03 14:00:00', 'CANCELED',    5, NULL, 28,   5, 1400.00),
    (36, '2026-02-03 16:00:00', 'CANCELED',    6, NULL, 29,   10, 2000.00);

SELECT setval(pg_get_serial_sequence('orders', 'id'), (SELECT MAX(id) FROM orders), true);
--rollback DELETE FROM orders;
