--liquibase formatted sql

--changeset marketplace:004-create-amenities

 CREATE TABLE amenities (
    id SERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE,
    categories_id INT NOT NULL,
    descriptions VARCHAR(255),
    price NUMERIC(6,2) NOT NULL,
    CONSTRAINT fk_services_categories_type_id
    FOREIGN KEY (categories_id) REFERENCES categories(id)
 );

--rollback DROP TABLE amenities;