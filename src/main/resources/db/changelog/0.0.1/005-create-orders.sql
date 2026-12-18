--liquibase formatted sql

--changeset marketplace:005-create-orders
CREATE TABLE orders (
    id SERIAL PRIMARY KEY,
    create_order TIMESTAMP NOT NULL,
    status VARCHAR(30) NOT NULL
    CONSTRAINT ch_status check ( status IN ('CREATED_NEW','APPOINTED','COMPLETED','CANCELED')),
    user_id INT NOT NULL,
    booster_id INT,
    manager_id INT,
    amenities_id INT NOT NULL,
    price NUMERIC(6,2) NOT NULL,
    CONSTRAINT fk_order_user_id
    FOREIGN KEY (user_id) REFERENCES accounts(id),
    CONSTRAINT fk_order_booster_id
    FOREIGN KEY (booster_id) REFERENCES accounts(id),
    CONSTRAINT fk_order_manager_id
    FOREIGN KEY (manager_id) REFERENCES accounts(id),
    CONSTRAINT fk_order_service_id
    FOREIGN KEY (amenities_id) REFERENCES amenities(id)
 );
--rollback DROP TABLE orders;