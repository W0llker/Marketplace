--liquibase formatted sql

--changeset marketplace:007-create-booster-access

 CREATE TABLE booster_access (
    id SERIAL PRIMARY KEY,
    booster_id INT NOT NULL,
    categories_id INT NOT NULL,
    CONSTRAINT uk_booster_access UNIQUE (booster_id, categories_id),
    CONSTRAINT fk_access_booster_id
    FOREIGN KEY (booster_id) REFERENCES accounts(id),
    CONSTRAINT fk_access_categories_id
    FOREIGN KEY (categories_id) REFERENCES categories(id)
 );

--rollback DROP TABLE booster_access;