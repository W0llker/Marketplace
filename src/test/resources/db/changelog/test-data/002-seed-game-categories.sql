--liquibase formatted sql

--changeset marketplace:seed-game-categories
INSERT INTO game_categories (id, name_category) VALUES
    (1, 'Dota 2'),
    (2, 'World of Warcraft');

SELECT setval(pg_get_serial_sequence('game_categories', 'id'), (SELECT MAX(id) FROM game_categories), true);
--rollback DELETE FROM game_categories;
