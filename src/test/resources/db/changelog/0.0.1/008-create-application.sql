--liquibase formatted sql

--changeset marketplace:008-applications
 CREATE TABLE applications (
    id SERIAL PRIMARY KEY,
    application_id INT NOT NULL,
    order_id INT,
    type VARCHAR(30) NOT NULL
    CONSTRAINT check_type check (type IN ('BOOSTER','NEW_ACCESS','ORDER')),
    status VARCHAR(30) NOT NULL
    CONSTRAINT check_statis check (status IN('PENDING','APPROVED','REJECTED')),
    comment VARCHAR(255),
    manager_id INT,
    created TIMESTAMP NOT NULL,
    CONSTRAINT fk_application_account
    FOREIGN KEY (application_id) REFERENCES accounts(id),
    CONSTRAINT fk_application_order
    FOREIGN KEY (order_id) REFERENCES orders(id),
    CONSTRAINT fk_application_manager
    FOREIGN KEY (manager_id) REFERENCES accounts(id),
    CONSTRAINT check_application_order check
    ((type = 'BOOSTER' and order_id IS NULL)
    OR (type = 'ORDER' and order_id IS NOT NULL))
 );

--rollback DROP TABLE application