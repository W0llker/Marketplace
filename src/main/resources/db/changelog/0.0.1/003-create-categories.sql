--liquibase formatted sql

--changeset marketplace:003-create-categories

 CREATE TABLE categories (
    id SERIAL PRIMARY KEY,
    name VARCHAR(50) not null unique,
    description VARCHAR(150) not null,
    game_id INT NOT NULL,
    CONSTRAINT fk_type_categories_id
    FOREIGN KEY (game_id) REFERENCES games(id)
 );

 --rollback DROP TABLE categories