--liquibase formatted sql

--changeset marketplace:009-create-application_categories

CREATE TABLE application_categories (
    application_id INT NOT NULL,
    categories_id INT NOT NULL,
    PRIMARY KEY (application_id, categories_id),
    CONSTRAINT fk_app_cat_application FOREIGN KEY (application_id)
        REFERENCES applications(id),
    CONSTRAINT fk_app_cat_categories FOREIGN KEY (categories_id)
        REFERENCES categories(id)
);
--rollback DROP TABLE application_categories;