--liquibase formatted sql

--changeset marketplace:seed-amenities
-- 4 service packages per category (10 categories x 4 = 40 amenities)
-- Categories 1-5: Dota 2, categories 6-10: World of Warcraft
INSERT INTO amenities (id, name, categories_id, descriptions, price) VALUES
    -- Dota 2 MMR Boost (category 1)
    (1,  'Dota 2 MMR Boost - Standard',         1,  'Increase MMR by 300 points in ranked matches',                     1500.00),
    (2,  'Dota 2 MMR Boost - Advanced',         1,  'Increase MMR by 600 points in ranked matches',                     2700.00),
    (3,  'Dota 2 MMR Boost - Pro',              1,  'Increase MMR by 1000 points in ranked matches',                    4200.00),
    (4,  'Dota 2 MMR Boost - Legendary',        1,  'Increase MMR by 1500 points in ranked matches',                    6000.00),
    -- Dota 2 Rank Medal Boost (category 2)
    (5,  'Dota 2 Rank Medal Boost - Standard',  2,  'Reach the next rank medal (+1 medal)',                             1300.00),
    (6,  'Dota 2 Rank Medal Boost - Advanced',  2,  'Climb 2 rank medals',                                              2400.00),
    (7,  'Dota 2 Rank Medal Boost - Pro',       2,  'Climb 3 rank medals',                                              3500.00),
    (8,  'Dota 2 Rank Medal Boost - Legendary', 2,  'Climb 4 rank medals',                                              4800.00),
    -- Dota 2 Coaching (category 3)
    (9,  'Dota 2 Coaching - Standard',          3,  'Personal coaching session, 1 hour',                                 800.00),
    (10, 'Dota 2 Coaching - Advanced',          3,  'Personal coaching session, 2 hours',                               1500.00),
    (11, 'Dota 2 Coaching - Pro',               3,  'Personal coaching session, 4 hours',                               2800.00),
    (12, 'Dota 2 Coaching - Legendary',         3,  'Personal coaching session, 8 hours',                               5000.00),
    -- Dota 2 Behavior Score (category 4)
    (13, 'Dota 2 Behavior Score - Standard',    4,  'Increase Behavior Score by 2000 points',                            600.00),
    (14, 'Dota 2 Behavior Score - Advanced',    4,  'Increase Behavior Score by 4000 points',                           1100.00),
    (15, 'Dota 2 Behavior Score - Pro',         4,  'Increase Behavior Score by 6000 points',                           1600.00),
    (16, 'Dota 2 Behavior Score - Legendary',   4,  'Increase Behavior Score by 8000 points',                           2200.00),
    -- Dota 2 Account Leveling (category 5)
    (17, 'Dota 2 Account Leveling - Standard',  5,  'Level up the account to level 30',                                 1400.00),
    (18, 'Dota 2 Account Leveling - Advanced',  5,  'Level up the account to level 50',                                 2600.00),
    (19, 'Dota 2 Account Leveling - Pro',       5,  'Level up the account to level 80',                                 4000.00),
    (20, 'Dota 2 Account Leveling - Legendary', 5,  'Level up the account to level 100',                                5500.00),
    -- WoW Mythic+ Boost (category 6)
    (21, 'WoW Mythic+ Boost - Standard',         6,  'Complete a Mythic+ 10 dungeon',                                   2500.00),
    (22, 'WoW Mythic+ Boost - Advanced',         6,  'Complete a Mythic+ 15 dungeon',                                   4000.00),
    (23, 'WoW Mythic+ Boost - Pro',              6,  'Complete a Mythic+ 18 dungeon',                                   5500.00),
    (24, 'WoW Mythic+ Boost - Legendary',        6,  'Complete a Mythic+ 20 or higher dungeon',                         7000.00),
    -- WoW Raid Carry (category 7)
    (25, 'WoW Raid Carry - Standard',            7,  'Full raid clear on Normal difficulty',                            2200.00),
    (26, 'WoW Raid Carry - Advanced',            7,  'Full raid clear on Heroic difficulty',                            3800.00),
    (27, 'WoW Raid Carry - Pro',                 7,  'Defeat 4 raid bosses on Mythic difficulty',                       5500.00),
    (28, 'WoW Raid Carry - Legendary',           7,  'Full raid clear on Mythic difficulty',                            8000.00),
    -- WoW Leveling (category 8)
    (29, 'WoW Leveling - Standard',              8,  'Level up a character from 60 to 70',                              1200.00),
    (30, 'WoW Leveling - Advanced',              8,  'Level up a character from 70 to 80',                              2200.00),
    (31, 'WoW Leveling - Pro',                   8,  'Level up a character from 1 to 80',                               4200.00),
    (32, 'WoW Leveling - Legendary',             8,  'Level up from 1 to 80 with professions and starter gear',        6000.00),
    -- WoW PvP Rating Boost (category 9)
    (33, 'WoW PvP Rating Boost - Standard',      9,  'Increase Arena or RBG rating by 200 points',                      1700.00),
    (34, 'WoW PvP Rating Boost - Advanced',      9,  'Increase Arena or RBG rating by 400 points',                      3100.00),
    (35, 'WoW PvP Rating Boost - Pro',           9,  'Increase Arena or RBG rating by 600 points',                      4500.00),
    (36, 'WoW PvP Rating Boost - Legendary',     9,  'Increase Arena or RBG rating by 800 points',                      6500.00),
    -- WoW Gear Boost (category 10)
    (37, 'WoW Gear Boost - Standard',            10, 'Get item level 600 gear',                                         2000.00),
    (38, 'WoW Gear Boost - Advanced',            10, 'Get item level 620 gear',                                         3500.00),
    (39, 'WoW Gear Boost - Pro',                 10, 'Get item level 635 gear',                                         5200.00),
    (40, 'WoW Gear Boost - Legendary',           10, 'Get item level 645+ gear',                                        7500.00);

SELECT setval(pg_get_serial_sequence('amenities', 'id'), (SELECT MAX(id) FROM amenities), true);
--rollback DELETE FROM amenities;
