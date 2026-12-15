--liquibase formatted sql

--changeset marketplace:003-create-game-categories-type

 CREATE TABLE game_categories_type (
    id SERIAL PRIMARY KEY,
    name_type VARCHAR(50) not null unique,
    description VARCHAR(150) not null,
    categories_id INT NOT NULL,
    CONSTRAINT fk_type_categories_id
    FOREIGN KEY (categories_id) REFERENCES game_categories(id)
 );