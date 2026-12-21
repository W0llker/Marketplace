--liquibase formatted sql

--changeset marketplace:seed-games
INSERT INTO games (id, name) VALUES
    (1, 'Dota 2'),
    (2, 'World of Warcraft');

SELECT setval(pg_get_serial_sequence('games', 'id'), (SELECT MAX(id) FROM games), true);
--rollback DELETE FROM games;
