BEGIN ;
TRUNCATE TABLE "scale_options" CASCADE;
TRUNCATE TABLE "choice" CASCADE;
TRUNCATE TABLE "yes_no_question" CASCADE;
TRUNCATE TABLE "open_question" CASCADE;
TRUNCATE TABLE "scale_question" CASCADE;
TRUNCATE TABLE "single_choice_question_possible_choices" CASCADE;
TRUNCATE TABLE "multiple_choice_question_possible_choices" CASCADE;
TRUNCATE TABLE "single_choice_question" CASCADE;
TRUNCATE TABLE "multiple_choice_question" CASCADE;
TRUNCATE TABLE "flow" CASCADE;
TRUNCATE TABLE "subtheme" CASCADE;
TRUNCATE TABLE "project" CASCADE;
TRUNCATE TABLE "users" CASCADE;
TRUNCATE TABLE "installation" CASCADE;
TRUNCATE TABLE "organization" CASCADE;
TRUNCATE TABLE "statement" CASCADE;




-- Insert into organization table with specific ID
INSERT INTO "organization" (id, name, description, organization_type, is_blocked)
VALUES (100, 'City of Antwerp Group',
        'The City of Antwerp Group is a collective entity within the municipal administration of Antwerp, responsible for coordinating city services and initiatives',
        'GOVERNMENT', FALSE);

-- Insert into installation table with specific organization_id
INSERT INTO "installation" (id, organization_id, city, country, location)
VALUES (100, 100, 'Antwerp', 'Belgium', 'SCHOOL'),
       (200, 100, 'Antwerp', 'Belgium', 'UNIVERSITY'),
       (300, 100, 'Brussels', 'Belgium', 'LIBRARY');

-- Insert into users table with specific organization_id and ids
INSERT INTO "users" (id, first_name, last_name, username, password, is_blocked, role, organization_id, dtype)
VALUES (100, 'Hamed', 'Mahdavi', 'hamedAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE,
        'ORG_ADMIN', 100, 'DISC_ORG_ADMIN'),
       (200, 'Josiane', 'Popa', 'josie', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE,
        'FACILITATOR', 100, 'ROLE_ORG_FACILITATOR');

-- Insert another user with specific id
INSERT INTO "users" (id, first_name, last_name, username, password, is_blocked, block_expiration_time, role, dtype)
VALUES (3, 'hamed', 'mahdavi', 'votify', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE, null,
        'PLATFORM_ADMIN', 'ROLE_PLATFORM_ADMIN');

-- Insert into project table with specific organization_id
INSERT INTO "project" (id, deadline, project_status, start_data, organization_id, description, image_url, name)
VALUES (100, '2024-06-30', 'ONGOING', '2024-05-23', 100,
        'The Elections project aims to increase voter awareness and participation in the upcoming elections in Antwerp.',
        'https://habitatbroward.org/wp-content/uploads/2020/01/10-Benefits-Showing-Why-Education-Is-Important-to-Our-Society.jpg', 'Elections');

-- Insert into subtheme table with specific project_id
INSERT INTO "subtheme" (id, project_id, name, description)
VALUES (100, 100, 'Elections 2024',
        'The Elections 2024 sub-theme focuses on increasing voter awareness and participation in the upcoming regional, federal, European, and municipal elections in Antwerp.'),
       (200, 100, 'European Elections',
        'The European Elections sub-theme focuses on increasing voter awareness and participation in the European elections.');

-- Insert into statement table with specific id
INSERT INTO "statement" (id, statement)
VALUES (1, 'Antwerp will hold several important elections in 2024, including regional, federal, and European ones. Belgian nationals must vote, while EU and non-EU citizens must register.'),
       (2, 'The European elections on June 9, 2024, will elect representatives to the European Parliament. Belgian nationals and resident EU citizens aged 16+ can vote, with non-Belgian EU citizens needing to register.');

-- Insert into flow table with specific subtheme_id
INSERT INTO "flow" (flow_id, flow_type, is_active, subtheme_id, name)
VALUES (100, 'CIRCULAR', TRUE, 100, '2024 Elections Circular Flow'),
       (200, 'CIRCULAR', TRUE, 200, 'European Elections Circular Flow');

-- Insert into statement table with specific flow_flow_id
INSERT INTO "statement" (id, flow_flow_id, statement)
VALUES (3, 100, 'Antwerp will hold several important elections in 2024, including regional, federal, and European ones. Belgian nationals must vote, while EU and non-EU citizens must register.'),
       (4, 200, 'The European elections on June 9, 2024, will elect representatives to the European Parliament. Belgian nationals and resident EU citizens aged 16+ can vote, with non-Belgian EU citizens needing to register.');

-- Insert into yes_no_question table with specific id and flow_flow_id
INSERT INTO "yes_no_question" (id, flow_flow_id, question_content)
VALUES
    (101, 100, 'Are you aware of the upcoming regional, federal, European, and municipal elections in Antwerp in 2024?'),
    (102, 100, 'Do you plan to participate in any of the upcoming elections in 2024?'),
    (103, 100, 'Do you feel that efforts to encourage young people to vote have been effective?'),
    (104, 100, 'Do you feel you have enough information about the candidates and their platforms to make an informed decision?'),
    (105, 200, 'Do you plan to participate in the upcoming European elections in 2024?'),
    (106, 200, 'Are you aware that 16 and 17-year-olds are eligible to vote in the European elections in Belgium for the first time?'),
    (107, 200, 'Do you feel that efforts to encourage young people to vote have been effective?'),
    (108, 200, 'Do you feel you have enough information about the different parliaments to make an informed decision?'),
    (109, 200, 'Do you think the European Union plays an important role in your daily life?'),
    (110, 200, 'Do you believe that your vote in the European elections can make a difference?'),
    (111, 200, 'Are you satisfied with the current representation of your country in the European Parliament?'),
    (112, 200, 'Do you think the European Union should have more power to address global issues such as climate change?'),
    (113, 200, 'Are you aware of the main issues being debated in the upcoming European elections?'),
    (114, 200, 'Do you think that more should be done to promote voter turnout in the European elections?'),
    (115, 200, 'Do you feel that the media provides adequate coverage of the European elections and their importance?'),
    (116, 200, 'Are you interested in learning more about the candidates running for the European Parliament?'),
    (117, 200, 'Do you think that young people’s interests are adequately represented in the European Parliament?'),
    (118, 200, 'Do you feel that the European Union effectively protects the rights of its citizens?');

-- Insert into open_question table with specific id and flow_flow_id
INSERT INTO "open_question" (id, flow_flow_id, question_content)
VALUES
    (201, 100, 'What motivates you to participate in the elections?'),
    (202, 100, 'What factors might prevent you from participating in the elections?'),
    (203, 100, 'Where do you primarily get information about the upcoming elections?');

-- Insert into scale_question table with specific id and flow_flow_id
INSERT INTO "scale_question" (id, flow_flow_id, question_content)
VALUES
    (301, 100, 'How well-informed do you feel about the upcoming elections?'),
    (302, 200, 'How confident are you in your understanding of the European Unions role and functions?'),
    (303, 200, 'How likely are you to vote in the upcoming European elections?');

-- Insert into scale_options table with specific option_number and question_id
INSERT INTO "scale_options" (option_number, question_id, option_text)
VALUES
    (101, 301, 'Not informed at all'),
    (102, 301, 'Little informed'),
    (103, 301, 'Moderately informed'),
    (104, 301, 'Well informed'),
    (105, 301, 'I know everything that is humanly possible to know about it'),

    (101, 302, 'Not confident at all'),
    (102, 302, 'Slightly confident'),
    (103, 302, 'Moderately confident'),
    (104, 302, 'Very confident'),
    (105, 302, 'Extremely confident'),

    (101, 303, 'Not likely at all'),
    (102, 303, 'Slightly likely'),
    (103, 303, 'Moderately likely'),
    (104, 303, 'Very likely'),
    (105, 303, 'Extremely likely');

-- Insert into single_choice_question table with specific id and flow_flow_id
INSERT INTO "single_choice_question" (id, flow_flow_id, question_content)
VALUES
    (401, 100, 'Where do you primarily get information about the upcoming elections?'),
    (402, 200, 'Where do you primarily get information about the upcoming elections?');

-- Insert into choice table with specific id and value
INSERT INTO "choice" (id, value)
VALUES
    (101, 'Social media'),
    (102, 'News websites'),
    (103, 'Family/friends'),
    (104, 'School/university'),
    (105, 'Civic duty'),
    (106, 'Influence on local/community decisions'),
    (107, 'Influence on European policies'),
    (108, 'Lack of interest'),
    (109, 'Lack of knowledge about candidates/issues'),
    (110, 'Difficulty registering to vote'),
    (111, 'Climate change/environment'),
    (112, 'Economy/jobs'),
    (113, 'Education'),
    (114, 'Healthcare'),
    (115, 'Immigration'),
    (116, 'Social media'),
    (117, 'News websites'),
    (118, 'Family/friends'),
    (119, 'School/university'),
    (120, 'Desire for change in European policies'),
    (121, 'Belief in the importance of European unity'),
    (122, 'Concern about specific European issues (e.g., climate change, immigration)'),
    (123, 'Belief in the power of individual votes to make a difference'),
    (124, 'Sense of civic duty or responsibility'),
    (125, 'Desire to influence European decision-making'),
    (126, 'Interest in specific European candidates or parties'),
    (127, 'Lack of trust in the political system or candidates'),
    (128, 'Feeling that my vote will not make a difference'),
    (129, 'Disinterest or apathy towards European politics'),
    (130, 'Difficulty in accessing polling stations'),
    (131, 'Confusion or lack of information about voting procedures'),
    (132, 'Personal or work commitments conflicting with election day'),
    (133, 'Belief that others will adequately represent my views'),
    (134, 'Climate change and environmental protection'),
    (135, 'Economic stability and job creation'),
    (136, 'Immigration and refugee policies'),
    (137, 'Healthcare and public health initiatives'),
    (138, 'Education and investment in human capital'),
    (139, 'European Unions role in international relations and security'),
    (140, 'Social justice and equality issues');

-- Insert into single_choice_question_possible_choices table with specific possible_choices_id and single_choice_question_id
INSERT INTO "single_choice_question_possible_choices" (possible_choices_id, single_choice_question_id)
VALUES
    (101, 401),
    (102, 401),
    (103, 401),
    (104, 401),
    (116, 402),
    (117, 402),
    (118, 402),
    (119, 402);

-- Insert into multiple_choice_question table with specific id and flow_flow_id
INSERT INTO "multiple_choice_question" (id, flow_flow_id, question_content)
VALUES
    (501, 100, 'What motivates you to participate in the elections? (Select all that apply)'),
    (502, 100, 'What factors might prevent you from participating in the elections? (Select all that apply)'),
    (503, 100, 'What issues are most important to you in these elections?'),
    (504, 200, 'What motivates you to participate in the European elections? (Select all that apply)'),
    (505, 200, 'What factors might prevent you from participating in the European elections? (Select all that apply)'),
    (506, 200, 'What issues are most important to you in the European elections?');

-- Insert into multiple_choice_question_possible_choices table with specific multiple_choice_question_id and possible_choices_id
INSERT INTO "multiple_choice_question_possible_choices" (multiple_choice_question_id, possible_choices_id)
VALUES
    (501, 105),
    (501, 106),
    (501, 107),
    (502, 108),
    (502, 109),
    (502, 110),
    (503, 111),
    (503, 112),
    (503, 113),
    (503, 114),
    (503, 115),
    (504, 120),
    (504, 121),
    (504, 122),
    (504, 123),
    (504, 124),
    (504, 125),
    (504, 126),
    (505, 127),
    (505, 128),
    (505, 129),
    (505, 130),
    (505, 131),
    (505, 132),
    (505, 133),
    (506, 134),
    (506, 135),
    (506, 136),
    (506, 137),
    (506, 138),
    (506, 139),
    (506, 140);

INSERT INTO installation_flows(id,flows_id,installation_id)
values (100,100,200),
       (200,200,200);
values (1,1,2),
       (2,2,2);


SELECT setval('organization_id_seq', (SELECT MAX(id) FROM "organization") + 1);
SELECT setval('installation_id_seq', (SELECT MAX(id) FROM "installation") + 1);
SELECT setval('users_id_seq', (SELECT MAX(id) FROM "users") + 1);
SELECT setval('project_id_seq', (SELECT MAX(id) FROM "project") + 1);
SELECT setval('subtheme_id_seq', (SELECT MAX(id) FROM "subtheme") + 1);
SELECT setval('statement_id_seq', (SELECT MAX(id) FROM "statement") + 1);
SELECT setval('flow_flow_id_seq', (SELECT MAX(flow_id) FROM "flow") + 1);
SELECT setval('choice_id_seq', (SELECT MAX(id) FROM "choice") + 1);
SELECT setval('installation_flows_id_seq', (SELECT MAX(id) FROM "installation_flows") + 1);

COMMIT;
