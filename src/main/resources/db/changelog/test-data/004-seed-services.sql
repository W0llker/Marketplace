--liquibase formatted sql

--changeset marketplace:seed-amenities
INSERT INTO amenities (id, name_services, type_id, descriptions, price) VALUES
    (1,  'Dota 2 MMR Boost - Standard',        1,  'Test service package for Dota 2 MMR Boost',        1500.00),
    (2,  'Dota 2 Rank Medal Boost - Standard', 2,  'Test service package for Dota 2 Rank Medal Boost', 1300.00),
    (3,  'Dota 2 Coaching - Standard',         3,  'Test service package for Dota 2 Coaching',         800.00),
    (4,  'Dota 2 Behavior Score - Standard',   4,  'Test service package for Dota 2 Behavior Score',   600.00),
    (5,  'Dota 2 Account Leveling - Standard', 5,  'Test service package for Dota 2 Account Leveling', 1400.00),
    (6,  'WoW Mythic+ Boost - Standard',       6,  'Test service package for WoW Mythic+ Boost',       2500.00),
    (7,  'WoW Raid Carry - Standard',          7,  'Test service package for WoW Raid Carry',          2200.00),
    (8,  'WoW Leveling - Standard',            8,  'Test service package for WoW Leveling',            1200.00),
    (9,  'WoW PvP Rating Boost - Standard',    9,  'Test service package for WoW PvP Rating Boost',    1700.00),
    (10, 'WoW Gear Boost - Standard',          10, 'Test service package for WoW Gear Boost',          2000.00);

SELECT setval(pg_get_serial_sequence('amenities', 'id'), (SELECT MAX(id) FROM amenities), true);
--rollback DELETE FROM amenities;
