INSERT INTO "organization" (name, description, organization_type, is_blocked)
VALUES ('ABC Corporation', 'Technology solutions provider', 'TECHNOLOGY', FALSE);


INSERT INTO "users" (first_name, last_name, username, password, is_blocked, block_expiration_time, role, organization_id, dtype)
VALUES
    ('hamed', 'mahdavi', 'hamedAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE, null, 'ORG_ADMIN', 1, 'DISC_ORG_ADMIN');


INSERT INTO project (deadline, project_status, start_data, organization_id, description, image_url, name)
VALUES
    ('2024-06-30', 1, '2024-04-15', 1, 'Developing new AI-driven technology solutions.', 'https://example.com/image1.jpg', 'AI Innovations');


INSERT INTO installation (organization_id, location, city, country)
VALUES
    (1, 'SCHOOL', 'Antwerp', 'Belgium');

INSERT INTO subtheme (project_id, description, name)
VALUES (1, 'Analyze customer feedback to identify areas for improvement in product design.',
        'Customer Feedback Analysis');

INSERT INTO Flow (name, flow_type, subtheme_id, is_active)
VALUES ('Customer Survey Flow', 1, 1, true);


INSERT INTO multiple_choice_question (id, flow_flow_id, question_content)
VALUES (1, 1, 'What is the largest planet in our solar system?');


INSERT INTO yes_no_question (id, flow_flow_id, question_content)
VALUES (2, 1, 'Is climate change primarily caused by human activities?');

INSERT INTO open_question (id, flow_flow_id, question_content)
VALUES (3, 1, 'How does globalization affect local economies?');

INSERT INTO scale_question (id, flow_flow_id,  question_content)
VALUES
    (4, 1, 'How satisfied are you with the ease of navigation on our website?');



INSERT INTO installation_flows (installation_id, flows_id)
VALUES
    -- Installation 1
    (1, 1); -- Flow 1


INSERT INTO choice (id, value)
VALUES
    (1, 'Jupiter'), (2, 'Saturn'), (3, 'Mars'), (4, 'Venus');

INSERT INTO multiple_choice_question_possible_choices (multiple_choice_question_id, possible_choices_id)
VALUES
    (1, 1), (1, 2), (1, 3), (1, 4);

