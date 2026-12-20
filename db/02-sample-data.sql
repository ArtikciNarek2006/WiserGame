INSERT INTO category (id, name) VALUES
    (1, 'Team A'),
    (2, 'Team B');

INSERT INTO answer (id, text) VALUES
    (1, 'Mercury'),
    (2, 'Eight'),
    (3, 'Went'),
    (4, 'Honey');

INSERT INTO question (id, text, category_id, answer_id) VALUES
    (1, 'Which planet is closest to the Sun?', 1, 1),
    (2, 'How many sides does an octagon have?', 2, 2),
    (3, 'What is the past tense of "go"?', 1, 3),
    (4, 'What sweet food do bees make?', 2, 4);
