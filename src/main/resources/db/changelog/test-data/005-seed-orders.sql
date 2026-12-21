--liquibase formatted sql

--changeset marketplace:seed-orders
-- 30 completed orders with feedbacks (orders 1-30)
-- Booster in each order has access to the service type via booster_access
-- Amenities: 4 packages per category (category 1 -> ids 1-4, ..., category 10 -> ids 37-40)
INSERT INTO orders (id, create_order, status, user_id, booster_id, manager_id, amenities_id, price) VALUES
    -- Standard packages (categories 1-10)
    (1,  '2026-01-01 10:00:00', 'COMPLETED', 1,  16, 26, 1,  1500.00),
    (2,  '2026-01-02 10:00:00', 'COMPLETED', 2,  17, 27, 5,  1300.00),
    (3,  '2026-01-03 10:00:00', 'COMPLETED', 3,  18, 28, 9,  800.00),
    (4,  '2026-01-04 10:00:00', 'COMPLETED', 4,  19, 29, 13, 600.00),
    (5,  '2026-01-05 10:00:00', 'COMPLETED', 5,  20, 26, 17, 1400.00),
    (6,  '2026-01-06 10:00:00', 'COMPLETED', 6,  21, 27, 21, 2500.00),
    (7,  '2026-01-07 10:00:00', 'COMPLETED', 7,  22, 28, 25, 2200.00),
    (8,  '2026-01-08 10:00:00', 'COMPLETED', 8,  23, 29, 29, 1200.00),
    (9,  '2026-01-09 10:00:00', 'COMPLETED', 9,  24, 26, 33, 1700.00),
    (10, '2026-01-10 10:00:00', 'COMPLETED', 10, 25, 27, 37, 2000.00),
    -- Advanced packages (categories 1-10)
    (11, '2026-01-11 10:00:00', 'COMPLETED', 11, 21, 28, 2,  2700.00),
    (12, '2026-01-12 10:00:00', 'COMPLETED', 12, 25, 29, 6,  2400.00),
    (13, '2026-01-13 10:00:00', 'COMPLETED', 13, 23, 26, 10, 1500.00),
    (14, '2026-01-14 10:00:00', 'COMPLETED', 1,  18, 27, 14, 1100.00),
    (15, '2026-01-15 10:00:00', 'COMPLETED', 2,  23, 28, 18, 2600.00),
    (16, '2026-01-16 10:00:00', 'COMPLETED', 3,  16, 29, 22, 4000.00),
    (17, '2026-01-17 10:00:00', 'COMPLETED', 4,  17, 26, 26, 3800.00),
    (18, '2026-01-18 10:00:00', 'COMPLETED', 5,  18, 27, 30, 2200.00),
    (19, '2026-01-19 10:00:00', 'COMPLETED', 6,  19, 28, 34, 3100.00),
    (20, '2026-01-20 10:00:00', 'COMPLETED', 7,  20, 29, 38, 3500.00),
    -- Pro packages (categories 1-10)
    (21, '2026-01-21 10:00:00', 'COMPLETED', 8,  24, 26, 3,  4200.00),
    (22, '2026-01-22 10:00:00', 'COMPLETED', 9,  16, 27, 7,  3500.00),
    (23, '2026-01-23 10:00:00', 'COMPLETED', 10, 17, 28, 11, 2800.00),
    (24, '2026-01-24 10:00:00', 'COMPLETED', 11, 19, 29, 15, 1600.00),
    (25, '2026-01-25 10:00:00', 'COMPLETED', 12, 25, 26, 19, 4000.00),
    (26, '2026-01-26 10:00:00', 'COMPLETED', 13, 21, 27, 23, 5500.00),
    (27, '2026-01-27 10:00:00', 'COMPLETED', 1,  22, 28, 27, 5500.00),
    (28, '2026-01-28 10:00:00', 'COMPLETED', 2,  23, 29, 31, 4200.00),
    (29, '2026-01-29 10:00:00', 'COMPLETED', 3,  24, 26, 35, 4500.00),
    (30, '2026-01-30 10:00:00', 'COMPLETED', 4,  25, 27, 39, 5200.00);

-- Orders in other statuses (31-36)
INSERT INTO orders (id, create_order, status, user_id, booster_id, manager_id, amenities_id, price) VALUES
    (31, '2026-02-01 10:00:00', 'CREATED_NEW', 1, NULL, NULL, 4,  6000.00),
    (32, '2026-02-01 11:30:00', 'CREATED_NEW', 2, NULL, NULL, 24, 7000.00),
    (33, '2026-02-02 09:00:00', 'APPOINTED',   3, 18,   26,   12, 5000.00),
    (34, '2026-02-02 12:00:00', 'APPOINTED',   4, 16,   27,   24, 7000.00),
    (35, '2026-02-03 14:00:00', 'CANCELED',    5, NULL, 28,   20, 5500.00),
    (36, '2026-02-03 16:00:00', 'CANCELED',    6, NULL, 29,   40, 7500.00);

SELECT setval(pg_get_serial_sequence('orders', 'id'), (SELECT MAX(id) FROM orders), true);
--rollback DELETE FROM orders;
