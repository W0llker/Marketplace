--liquibase formatted sql

--changeset marketplace:001-create-accounts

 CREATE TABLE IF NOT EXISTS accounts (
    id SERIAL PRIMARY KEY,
    login VARCHAR(85) not null unique,
    email VARCHAR(255) not null unique,
    password VARCHAR(100) not null ,
    region VARCHAR(30),
    account_role varchar(30) not null
    CONSTRAINT chk_account_role check ( account_role in ('USER','BOOSTER','MANAGER')),
    status_account varchar(30) not null
    constraint chk_account_status check ( status_account in (  'ACTIVE','INACTIVE','BANNED')),
    is_verified boolean,
    verfication_token VARCHAR(255) NOT NULL,
    reset_toke VARCHAR(255)
 );

--rollback DROP TABLE accounts