--liquibase formatted sql

--changeset marketplace:seed-game-categories-type
-- Dota 2 service types (categories_id = 1)
INSERT INTO game_categories_type (id, name_type, description, categories_id) VALUES
    (1, 'Dota 2 MMR Boost',         'Increase MMR in ranked matches',   1),
    (2, 'Dota 2 Rank Medal Boost',  'Reach the next rank medal',        1),
    (3, 'Dota 2 Coaching',          'Personal coaching session',        1),
    (4, 'Dota 2 Behavior Score',    'Improve behavior score',           1),
    (5, 'Dota 2 Account Leveling',  'Level up Dota account',            1);

-- World of Warcraft service types (categories_id = 2)
INSERT INTO game_categories_type (id, name_type, description, categories_id) VALUES
    (6,  'WoW Mythic+ Boost',       'Complete high-level Mythic+ dungeons',   2),
    (7,  'WoW Raid Carry',          'Complete raid bosses on any difficulty', 2),
    (8,  'WoW Leveling',            'Level up a character to max level',      2),
    (9,  'WoW PvP Rating Boost',    'Increase Arena or RBG rating',           2),
    (10, 'WoW Gear Boost',          'Get high item level gear',               2);

SELECT setval(pg_get_serial_sequence('game_categories_type', 'id'), (SELECT MAX(id) FROM game_categories_type), true);
--rollback DELETE FROM game_categories_type;
