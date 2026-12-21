--liquibase formatted sql

--changeset marketplace:seed-booster-access
-- Each booster has access to 3 service types and always covers both games
-- Types 1-5: Dota 2, types 6-10: World of Warcraft
INSERT INTO booster_access (id, booster_id, categories_id) VALUES
    (1,  16, 1),
    (2,  16, 2),
    (3,  16, 6),
    (4,  17, 2),
    (5,  17, 3),
    (6,  17, 7),
    (7,  18, 3),
    (8,  18, 4),
    (9,  18, 8),
    (10, 19, 4),
    (11, 19, 5),
    (12, 19, 9),
    (13, 20, 5),
    (14, 20, 1),
    (15, 20, 10),
    (16, 21, 1),
    (17, 21, 3),
    (18, 21, 6),
    (19, 22, 2),
    (20, 22, 4),
    (21, 22, 7),
    (22, 23, 3),
    (23, 23, 5),
    (24, 23, 8),
    (25, 24, 4),
    (26, 24, 1),
    (27, 24, 9),
    (28, 25, 5),
    (29, 25, 2),
    (30, 25, 10);

SELECT setval(pg_get_serial_sequence('booster_access', 'id'), (SELECT MAX(id) FROM booster_access), true);
--rollback DELETE FROM booster_access;
