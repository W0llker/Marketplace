--liquibase formatted sql

--changeset marketplace:seed-accounts
INSERT INTO accounts (id, login, email, password, region, account_role, status_account) VALUES
    (1,  'user1',    'user1@example.com',    '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Moscow',           'USER',    'ACTIVE'),
    (2,  'user2',    'user2@example.com',    '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Saint Petersburg', 'USER',    'ACTIVE'),
    (3,  'user3',    'user3@example.com',    '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Kazan',            'USER',    'ACTIVE'),
    (4,  'user4',    'user4@example.com',    '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Novosibirsk',      'USER',    'ACTIVE'),
    (5,  'user5',    'user5@example.com',    '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Yekaterinburg',    'USER',    'ACTIVE'),
    (6,  'user6',    'user6@example.com',    '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Moscow',           'USER',    'ACTIVE'),
    (7,  'user7',    'user7@example.com',    '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Almaty',           'USER',    'ACTIVE'),
    (8,  'user8',    'user8@example.com',    '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Minsk',            'USER',    'ACTIVE'),
    (9,  'user9',    'user9@example.com',    '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Kazan',            'USER',    'ACTIVE'),
    (10, 'user10',   'user10@example.com',   '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Moscow',           'USER',    'ACTIVE'),
    (11, 'user11',   'user11@example.com',   '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Saint Petersburg', 'USER',    'ACTIVE'),
    (12, 'user12',   'user12@example.com',   '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Novosibirsk',      'USER',    'ACTIVE'),
    (13, 'user13',   'user13@example.com',   '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Yekaterinburg',    'USER',    'ACTIVE'),
    (14, 'user14',   'user14@example.com',   '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Almaty',           'USER',    'INACTIVE'),
    (15, 'user15',   'user15@example.com',   '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Minsk',            'USER',    'BANNED'),
    (16, 'booster1', 'booster1@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Moscow',           'BOOSTER', 'ACTIVE'),
    (17, 'booster2', 'booster2@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Saint Petersburg', 'BOOSTER', 'ACTIVE'),
    (18, 'booster3', 'booster3@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Kazan',            'BOOSTER', 'ACTIVE'),
    (19, 'booster4', 'booster4@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Novosibirsk',      'BOOSTER', 'ACTIVE'),
    (20, 'booster5', 'booster5@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Yekaterinburg',    'BOOSTER', 'ACTIVE'),
    (21, 'booster6', 'booster6@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Moscow',           'BOOSTER', 'ACTIVE'),
    (22, 'booster7', 'booster7@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Almaty',           'BOOSTER', 'ACTIVE'),
    (23, 'booster8', 'booster8@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Minsk',            'BOOSTER', 'ACTIVE'),
    (24, 'booster9', 'booster9@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Kazan',            'BOOSTER', 'ACTIVE'),
    (25, 'booster10','booster10@example.com','$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Moscow',           'BOOSTER', 'ACTIVE'),
    (26, 'manager1', 'manager1@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Moscow',           'MANAGER', 'ACTIVE'),
    (27, 'manager2', 'manager2@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Saint Petersburg', 'MANAGER', 'ACTIVE'),
    (28, 'manager3', 'manager3@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Kazan',            'MANAGER', 'ACTIVE'),
    (29, 'manager4', 'manager4@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Novosibirsk',      'MANAGER', 'ACTIVE'),
    (30, 'manager5', 'manager5@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Yekaterinburg',    'MANAGER', 'INACTIVE');

SELECT setval(pg_get_serial_sequence('accounts', 'id'), (SELECT MAX(id) FROM accounts), true);
--rollback DELETE FROM accounts;
