--liquibase formatted sql

--changeset marketplace:004-create-services

 CREATE TABLE amenities (
    id SERIAL PRIMARY KEY,
    name_services VARCHAR(50) NOT NULL UNIQUE,
    type_id INT NOT NULL,
    descriptions VARCHAR(255),
    price NUMERIC(6,2) NOT NULL,
    CONSTRAINT fk_services_categories_type_id
    FOREIGN KEY (type_id) REFERENCES game_categories_type(id)
 );

--rollback DROP TABLE services;