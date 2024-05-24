INSERT INTO "organization" (name, description, organization_type, is_blocked)
VALUES ('Karel De Grote', 'School', 'COLLEGE', FALSE);


-- password = password
INSERT INTO "users" (first_name, last_name, username, password, is_blocked, role, organization_id, dtype)
VALUES ('Bob', 'Mob', 'orgAdmin', '$2a$12$.Ezsj7vfgmCpqA5Lq6CkBuHS0Q3qHrQY6rmu/P9m2VF0H2WerhPci', FALSE, 'ORG_ADMIN', 1,
        'DISC_ORG_ADMIN'),
       ('FLex', 'Bom', 'facilitator', '$2a$12$.Ezsj7vfgmCpqA5Lq6CkBuHS0Q3qHrQY6rmu/P9m2VF0H2WerhPci', FALSE,
        'FACILITATOR', 1, 'ROLE_ORG_FACILITATOR'),
       ('Mister', 'Proper', 'platformAdmin', '$2a$12$.Ezsj7vfgmCpqA5Lq6CkBuHS0Q3qHrQY6rmu/P9m2VF0H2WerhPci', FALSE,
        'PLATFORM_ADMIN', 1, 'ROLE_PLATFORM_ADMIN');

-- insert with id 1 so i can use it in tests
INSERT INTO project (name, description, start_data, deadline, project_status, organization_id)
VALUES ('Sample Project 1', 'Sample project description 2', CURRENT_DATE, '2025-01-01', 1, 1),
       ('Sample Project 2', 'Sample project description 1', CURRENT_DATE, '2025-01-01', 1, 1),
       ('Sample Project 3', 'Sample project description 3', CURRENT_DATE, '2025-01-01', 1, 1);



INSERT INTO contact_info(email)
VALUES ('omar@email.com'),
       ('hamed@email.com'),
       ('leo@email.com');



INSERT INTO subtheme (name, description, project_id)
VALUES ('Subtheme Name 1', 'Subtheme Description 1', 1),
       ('Subtheme Name 2', 'Subtheme Description 2', 2),
       ('Subtheme Name 3', 'Subtheme Description 3', 3),
       ('Subtheme Name 4', 'Subtheme Description 4', 3);


INSERT INTO proposal(contact_email, description, creation_time, subtheme_id)
VALUES ('omar@email.com', 'improvement 1', '2024-05-10 12:00 PM', 1),
       ('hamed@email.com', 'improvement 1', '2024-05-10 01:00 PM', 1),
       ('leo@email.com', 'improvement 1', '2024-05-10 02:00 PM', 1);

INSERT INTO comment(proposal_id, email, text)
VALUES (2, 'sam@email.com', 'I agree with this idea'),
       (2, 'josie@email.com', 'I disagree with this idea'),
       (2, 'margarita@email.com', 'fantastic Idea!!!');


INSERT INTO flow (name, flow_type, subtheme_id, is_active)
VALUES ('name1', 1, 1, true),
       ('name2', 1, 1, true),
       ('name3', 1, 1, true);

-- Insert statements for MultipleChoiceQuestion
INSERT INTO multiple_choice_question (id, question_content, flow_flow_id)
VALUES (1, 'YOU SHOULD SEE ME ONCE', 1);

-- Insert statements for SingleChoiceQuestion
INSERT INTO single_choice_question (id, question_content, flow_flow_id)
VALUES (2, 'Question content for single choice', 1);
INSERT INTO single_choice_question (id, question_content, flow_flow_id)
VALUES (4, 'BIPBUP', 1);

-- Insert statements for SingleChoiceQuestion
INSERT INTO yes_no_question (id, question_content, flow_flow_id)
VALUES (3, 'Question content for yesno choice', 1);

INSERT INTO Choice (value, question_id)
VALUES ('Option 1 for question 1', 1),
       ('Option 2 for question 1', 1),
       ('Option 3 for question 1', 1),
       ('Option 1 for question 2', 2),
       ('Option 2 for question 2', 2),
       ('Option 3 for question 2', 2);
INSERT INTO multiple_choice_question_possible_choices (multiple_choice_question_id, possible_choices_id)
VALUES (1, 1),
       (1, 2),
       (1, 3);


INSERT INTO installation (organization_id, location, city, country)
VALUES (1, 'SCHOOL', 'City 1', 'Country 1'),
       (1, 'UNIVERSITY', 'City 2', 'Country 2')
        ,
       (1, 'COMPANY', 'City 3', 'Country 3')
        ,
       (1, 'SCHOOL', 'City 4', 'Country 4')
        ,
       (1, 'UNIVERSITY', 'City 5', 'Country 5')
        ,
       (1, 'COMPANY', 'City 6', 'Country 6');
