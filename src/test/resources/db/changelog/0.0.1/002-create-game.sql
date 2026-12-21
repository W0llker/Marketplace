--liquibase formatted sql

--changeset marketplace:001-games
 CREATE TABLE games (
    id SERIAL PRIMARY KEY,
    name VARCHAR(50) not null unique
 );

 --rollback drop table games