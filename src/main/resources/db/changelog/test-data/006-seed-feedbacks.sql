--liquibase formatted sql

--changeset marketplace:seed-feedbacks
INSERT INTO feedbacks (id, feedback, stars, order_id, user_id) VALUES
    (1,  'Feedback for completed order #1',  1, 1,  1),
    (2,  'Feedback for completed order #2',  2, 2,  2),
    (3,  'Feedback for completed order #3',  3, 3,  3),
    (4,  'Feedback for completed order #4',  4, 4,  4),
    (5,  'Feedback for completed order #5',  5, 5,  5),
    (6,  'Feedback for completed order #6',  1, 6,  6),
    (7,  'Feedback for completed order #7',  2, 7,  7),
    (8,  'Feedback for completed order #8',  3, 8,  8),
    (9,  'Feedback for completed order #9',  4, 9,  9),
    (10, 'Feedback for completed order #10', 5, 10, 10),
    (11, 'Feedback for completed order #11', 1, 11, 11),
    (12, 'Feedback for completed order #12', 2, 12, 12),
    (13, 'Feedback for completed order #13', 3, 13, 13),
    (14, 'Feedback for completed order #14', 4, 14, 1),
    (15, 'Feedback for completed order #15', 5, 15, 2),
    (16, 'Feedback for completed order #16', 1, 16, 3),
    (17, 'Feedback for completed order #17', 2, 17, 4),
    (18, 'Feedback for completed order #18', 3, 18, 5),
    (19, 'Feedback for completed order #19', 4, 19, 6),
    (20, 'Feedback for completed order #20', 5, 20, 7),
    (21, 'Feedback for completed order #21', 1, 21, 8),
    (22, 'Feedback for completed order #22', 2, 22, 9),
    (23, 'Feedback for completed order #23', 3, 23, 10),
    (24, 'Feedback for completed order #24', 4, 24, 11),
    (25, 'Feedback for completed order #25', 5, 25, 12),
    (26, 'Feedback for completed order #26', 1, 26, 13),
    (27, 'Feedback for completed order #27', 2, 27, 1),
    (28, 'Feedback for completed order #28', 3, 28, 2),
    (29, 'Feedback for completed order #29', 4, 29, 3),
    (30, 'Feedback for completed order #30', 5, 30, 4);

SELECT setval(pg_get_serial_sequence('feedbacks', 'id'), (SELECT MAX(id) FROM feedbacks), true);
--rollback DELETE FROM feedbacks;
