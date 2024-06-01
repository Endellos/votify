INSERT INTO "organization" (name, description, organization_type, is_blocked,block_expiration_time)
VALUES ('ABC Corporation', 'Technology solutions provider', 'TECHNOLOGY', TRUE,'2024-05-26 20:37:16.000000'),
       ('Green Earth Foundation', 'Environmental conservation organization', 'NONPROFIT', FALSE,null);


INSERT INTO "users" (first_name, last_name, username, password, is_blocked, block_expiration_time, role,
                     organization_id, dtype)
VALUES ('hamed', 'mahdavi', 'hamedAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE, null,
        'ORG_ADMIN', 1, 'DISC_ORG_ADMIN');

INSERT INTO "users" (first_name, last_name, username, password, is_blocked, block_expiration_time, role,
                     dtype)
VALUES ('hamed', 'mahdavi', 'votify', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE, null,
        'PLATFORM_ADMIN', 'ROLE_PLATFORM_ADMIN');


INSERT INTO "project" (deadline, project_status, start_data, organization_id, description, image_url, name)
VALUES ('2024-06-30', 'ONGOING', '2024-05-23', 1,
        'The Elections project aims to increase voter awareness and participation in the upcoming elections in Antwerp.',
        'https://example.com/image1.jpg', 'Elections');

INSERT INTO "statement" (statement)
VALUES ('Antwerp will hold several important elections in 2024, including regional, federal, and European ones. Belgian nationals must vote, while EU and non-EU citizens must register.'),
       ('The European elections on June 9, 2024, will elect representatives to the European Parliament. Belgian nationals and resident EU citizens aged 16+ can vote, with non-Belgian EU citizens needing to register.');



INSERT INTO installation (organization_id, location, city, country)
VALUES (1, 'SCHOOL', 'Antwerp', 'Belgium');

INSERT INTO subtheme (project_id, description, name)
VALUES (1, 'Analyze customer feedback to identify areas for improvement in product design.',
        'Customer Feedback Analysis'),
       (1, 'Conduct market research to understand consumer preferences and trends.', 'Market Research');

INSERT INTO "flow" (flow_type, is_active, statement_id, subtheme_id, name)
VALUES ('CIRCULAR', TRUE, 1, 1, '2024 Elections Circular Flow'),
       ('CIRCULAR', TRUE, 2, 2, 'European Elections Circular Flow');


INSERT INTO multiple_choice_question (id, flow_flow_id, question_content)
VALUES (1, 1, 'What is the largest planet in our solar system?'),
       (2, 2, 'What does DNA stand for?');


INSERT INTO yes_no_question (id, flow_flow_id, question_content)
VALUES (3, 1, 'Is climate change primarily caused by human activities?'),
       (4, 2, 'Do you agree that electric vehicles are a good alternative to fuel-based cars?');

INSERT INTO open_question (id, flow_flow_id, question_content)
VALUES (5, 1, 'How does globalization affect local economies?'),
       (6, 2, 'What are the social implications of artificial intelligence?');

INSERT INTO scale_question (id, flow_flow_id, question_content)
VALUES (7, 1, 'How satisfied are you with the ease of navigation on our website?'),
       (8, 2, 'On a scale from 1 to 10, how likely are you to purchase from us again?');

INSERT Into single_choice_question (id, flow_flow_id, question_content)
Values (9, 1, 'Which of the following is a greenhouse gas?'),
       (10, 2, 'Which of the following is a moon of Saturn?');


INSERT INTO installation_flows (installation_id, flows_id)
VALUES (1, 1),
       (1, 2);


INSERT INTO choice (id, value)
VALUES (1, 'Jupiter'),
       (2, 'Saturn'),
       (3, 'Mars'),
       (4, 'Venus'),
       (5, 'Deoxyribonucleic Acid'),
       (6, 'Ribonucleic Acid'),
       (7, 'Acid DNA'),
       (8, 'Basic DNA'),
       (9, 'Carbon Dioxide'),
       (10, 'Oxygen'),
       (11, 'Titan'),
       (12, 'Europa'),
       (13, 'Ganymede'),
       (14, 'Callisto');

INSERT INTO multiple_choice_question_possible_choices (multiple_choice_question_id, possible_choices_id)
VALUES (1, 1),
       (1, 2),
       (1, 3),
       (1, 4),
       (2, 5),
       (2, 6),
       (2, 7),
       (2, 8);

INSERT INTO single_choice_question_possible_choices (single_choice_question_id, possible_choices_id)
VALUES (9, 9),
       (9, 10),
       (9, 11),
       (9, 12),
       (10, 13),
       (10, 14);

INSERT INTO proposal (contact_email, description, image_url, creation_time, subtheme_id)
VALUES ('contact1@example.com', 'This is the first proposal.',
        'https://sportshub.cbsistatic.com/i/2023/08/30/396140fc-1692-4a2a-9a76-3d4707980773/adventure-time.jpg', NOW(),
        1),
       ('contact2@example.com', 'This is the second proposal.',
        'https://static1.cbrimages.com/wordpress/wp-content/uploads/2018/08/jake-the-dog-pure-css-adventure-time-wallpaper-by-sangreprimitiva-d5vs51f.jpg',
        NOW(), 1),
       ('contact3@example.com', 'This is the third proposal.',
        'https://www.syfy.com/sites/syfy/files/2020/04/marceline-jam.jpg', NOW(), 1),
       ('contact3@example.com', 'This is the third proposal.',
        'https://cdn.vox-cdn.com/thumbor/yD9wAvCqDc-QaAz7IJ9nN_Z5wPo=/0x0:1280x720/1200x0/filters:focal(0x0:1280x720):no_upscale()/cdn.vox-cdn.com/uploads/chorus_asset/file/12786965/maxresdefault.jpg',
        NOW(), 1);
