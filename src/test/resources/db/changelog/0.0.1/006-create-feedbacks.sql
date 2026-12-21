--liquibase formatted sql

--changeset marketplace:006-create-feedbacks

 CREATE TABLE feedbacks (
    id SERIAL PRIMARY KEY,
    feedback VARCHAR(300) NOT NULL,
    stars INT NOT NULL
    CONSTRAINT chk_stars check ( stars >= 1 and stars <= 5),
    order_id INT NOT NULL UNIQUE,
    user_id INT NOT NULL,
    CONSTRAINT fk_feedbacks_user_id
    FOREIGN KEY (user_id) REFERENCES accounts(id),
    CONSTRAINT fk_feedback_order_id
    FOREIGN KEY (order_id) REFERENCES orders(id)
 );

--rollback DROP TABLE feedbacks;