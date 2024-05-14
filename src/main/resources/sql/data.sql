INSERT INTO "organization" (name, description, organization_type, is_blocked)
VALUES ('Karel De Grote', 'School', 'COLLEGE', FALSE),
       ('City Of Antwerp', 'facilities and services', 'GOVERNMENT_AGENCY', FALSE),
       ('Another Organization', 'Another Category', 'COLLEGE', FALSE),
       ('Yet Another Organization', 'Yet Another Category', 'COLLEGE', FALSE),
       ('Organization 5', 'Category 5', 'COLLEGE', FALSE),
       ('Organization 6', 'Category 6', 'COLLEGE', FALSE),
       ('Organization 7', 'Category 7', 'COLLEGE', FALSE);


ALTER TABLE users
    DROP CONSTRAINT users_role_check;

-- passwords are all = test
INSERT INTO "users" ( first_name, last_name, username,
                     password, is_blocked, block_expiration_time, role, organization_id,
                     dtype)
VALUES ('hamed', 'mahdavi', 'hamedAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE,
        null, 'ORG_ADMIN', 1, 'DISC_ORG_ADMIN'),
       ( 'Margarita', 'Stoyanova', 'margaritaAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa',
        FALSE, null, 'ORG_ADMIN', 2, 'DISC_ORG_ADMIN'),
       ( 'omar', 'hammad', 'omarAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', TRUE,
        '2024/04/15 3:45 PM', 'ORG_ADMIN', 3, 'DISC_ORG_ADMIN'),
       ( 'josiane', 'popa', 'josiAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE,
        null, 'ORG_ADMIN', 4, 'DISC_ORG_ADMIN'),
       ( 'Leonid', 'romaniukha', 'leoAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE,
        null, 'ORG_ADMIN', 6, 'DISC_ORG_ADMIN'),
       ( 'Facilitator', '1', 'facilitator1', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE,
         null, 'FACILITATOR', 6, 'ROLE_ORG_FACILITATOR'),
       ( 'artem', 'diakunchak', 'artemAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE,
        null, 'ORG_ADMIN', 5, 'DISC_ORG_ADMIN');

INSERT INTO project (deadline, project_status, start_data, organization_id, description, image_url, name)
VALUES ('2024-06-30', 1, '2024-04-15', 1, 'Project 1 description', 'https://example.com/image1.jpg', 'Project 1'),
       ('2024-07-31', 2, '2024-05-01', 1, 'Project 2 description', 'https://example.com/image2.jpg', 'Project 2'),
       ('2024-08-15', 0, '2024-06-01', 1, 'Project 3 description', 'https://example.com/ image3.jpg', 'Project 3'),
    ('2024-08-15', 0, '2024-06-01', 1, 'Project 3 description', 'https://example.com/image3.jpg', 'Project 4'),
       ('2024-08-15', 0, '2024-06-01', 1, 'Project 3 description', 'https://example.com/image3.jpg', 'Project 5');

INSERT INTO subtheme (project_id, description, name)
VALUES (1, 'Description 1', 'Subtheme 1'),
       (1, 'Description 2', 'Subtheme 2'),
       (1, 'Description 3', 'Subtheme 3'),
       (1, 'Description 4', 'Subtheme 4'),
       (1, 'Description 5', 'Subtheme 5'),
       (1, 'Description 6', 'Subtheme 6');

INSERT INTO installation (organization_id,location, city, country)
VALUES (1,'SCHOOL', 'City 1', 'Country 1'),
       (1,'UNIVERSITY', 'City 2', 'Country 2'),
       (1,'COMPANY', 'City 3', 'Country 3'),
       (1,'SCHOOL', 'City 4', 'Country 4'),
       (1,'UNIVERSITY', 'City 5', 'Country 5'),
       (1,'COMPANY', 'City 6', 'Country 6');
INSERT INTO notes (age, education_level, martial_status, text)
VALUES (25, 1, 0, 'Text 1'),
       (30, 2, 1, 'Text 2'),
       (35, 3, 2, 'Text 3');
INSERT INTO interaction_session (end_time, installation_id, notes_id, start_time)
VALUES ('2024-01-01 12:00:00', 1, 1, '2024-01-01 10:00:00'),
       ('2024-01-02 15:00:00', 2, 2, '2024-01-02 13:00:00'),
       ('2024-01-03 18:00:00', 3, 3, '2024-01-03 16:00:00');

INSERT Into "token" (token, facilitator_id, expiration_timestamp)
VALUES ('5249e9f5-de84-4356-b931-333da8831a01', 1, '2025-01-01 12:00:00');

INSERT INTO Flow (name, flow_type, subtheme_id, is_active)
VALUES ('name1', 1, 1, true),
       ('name2', 1, 2, false),
       ('name3', 1, 3, true),
       ('name4', 1, 4, false),
       ('name5', 1, 5, true),
       ('name6', 1, 6, false);


INSERT INTO installation_flows (installation_id, flows_id)
VALUES (1, 1),
       (1, 2),
       (1, 3),
       (1, 4),
       (1, 5),
       (1, 6);


INSERT INTO subtheme (project_id, description, name)
VALUES (1, 'Description 1', 'Subtheme 1'),
       (1, 'Description 2', 'Subtheme 2'),
       (1, 'Description 3', 'Subtheme 3');


-- INSERT INTO notes (age, education_level, martial_status, text)
-- VALUES (25, 1, 0, 'Text 1'),
--        (30, 2, 1, 'Text 2'),
--        (35, 3, 2, 'Text 3');
-- INSERT INTO interaction_session (end_time, installation_id, notes_id, start_time)
-- VALUES ('2024-01-01 12:00:00', 1, 1, '2024-01-01 10:00:00'),
--        ('2024-01-02 15:00:00', 2, 2, '2024-01-02 13:00:00'),
--        ('2024-01-03 18:00:00', 3, 3, '2024-01-03 16:00:00');
--
-- INSERT Into "token" (token, facilitator_id, expiration_timestamp)
-- VALUES ('5249e9f5-de84-4356-b931-333da8831a01', 1, '2025-01-01 12:00:00');

INSERT INTO flow (name, flow_type, subtheme_id, is_active)
VALUES ('name1', 1, 1, false),
       ('name2', 1, 1, true),
       ('name3', 1, 1, true);



-- Insert statements for MultipleChoiceQuestion
INSERT INTO multiple_choice_question (id, question_content, flow_id)
VALUES (1, 'What is the capital of France?', 1);

-- Insert statements for SingleChoiceQuestion
INSERT INTO single_choice_question (id, question_content, flow_id)
VALUES  (2,'Which of the following is a programming language?', 1);

-- Insert statements for YesNoQuestion
INSERT INTO yes_no_question (id, question_content, flow_id)
VALUES  (3,'Is Python a dynamically typed language?', 1);

-- Insert statements for OpenQuestion
INSERT INTO open_question (id, question_content, flow_id)
VALUES  (4,'Explain the concept of Object-Oriented Programming (OOP)', 1);

-- Insert statements for ScaleQuestion
INSERT INTO scale_question (id, question_content, flow_id)
VALUES  (5,'On a scale of 1 to 10, how comfortable are you with recursion?', 1);

-- Insert possible choices for multiple choice questions
INSERT INTO choice (value, question_id)
VALUES
    ('Paris', 1),
    ('Berlin', 1),
    ('London', 1),
    ('Java', 2),
    ('HTML', 2),
    ('CSS', 2);

-- Insert possible choices for single choice questions
INSERT INTO choice (value, question_id)
VALUES
    ('Yes', 3),
    ('No', 3);

-- Link possible choices to multiple choice questions
INSERT INTO multiple_choice_question_possible_choices (multiple_choice_question_id, possible_choices_id)
VALUES (1, 1), (1, 2), (1, 3);
-- Link possible choices to multiple choice questions
INSERT INTO public.single_choice_question_possible_choices(single_choice_question_id, possible_choices_id)
VALUES (2, 4), (2, 5), (2, 6);