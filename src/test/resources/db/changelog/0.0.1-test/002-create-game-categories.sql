--liquibase formatted sql

--changeset marketplace:001-game-categories

 CREATE TABLE game_categories (
    id SERIAL PRIMARY KEY,
    name_category VARCHAR(50) not null unique
 );

 --rollback drop table game_categories