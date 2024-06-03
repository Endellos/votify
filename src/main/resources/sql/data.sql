INSERT INTO "organization" (name, description, organization_type, is_blocked)
VALUES ('City of Antwerp Group',
        'The City of Antwerp Group is  a collective entity within the municipal administration of Antwerp, responsible for coordinating city services and initiatives',
        'GOVERNMENT', FALSE);

INSERT INTO "installation" (organization_id, city, country, location)
VALUES (1, 'Antwerp', 'Belgium', 'SCHOOL'),
       (1, 'Antwerp', 'Belgium', 'UNIVERSITY'),
       (1, 'Brussels', 'Belgium', 'LIBRARY');

INSERT INTO "users" (first_name, last_name, username, password, is_blocked, role, organization_id, dtype)
VALUES ('Hamed', 'Mahdavi', 'hamedAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE,
        'ORG_ADMIN', 1, 'DISC_ORG_ADMIN'),
       ('Josiane', 'Popa', 'josie', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE,
        'FACILITATOR', 1, 'ROLE_ORG_FACILITATOR');


INSERT INTO "users" (first_name, last_name, username, password, is_blocked, block_expiration_time, role,
                     dtype)
VALUES ('hamed', 'mahdavi', 'votify', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE, null,
        'PLATFORM_ADMIN', 'ROLE_PLATFORM_ADMIN');

INSERT INTO "project" (deadline, project_status, start_data, organization_id, description, image_url, name)
VALUES ('2024-06-30', 'ONGOING', '2024-05-23', 1,
        'The Elections project aims to increase voter awareness and participation in the upcoming elections in Antwerp.',
        'https://habitatbroward.org/wp-content/uploads/2020/01/10-Benefits-Showing-Why-Education-Is-Important-to-Our-Society.jpg', 'Elections');

INSERT INTO "subtheme" (project_id, name, description)
VALUES (1, 'Elections 2024',
        'The Elections 2024 sub-theme focuses on increasing voter awareness and participation in the upcoming regional, federal, European, and municipal elections in Antwerp.'),
       (1, 'European Elections',
        'The European Elections sub-theme focuses on increasing voter awareness and participation in the European elections.');

INSERT INTO "statement" (statement)
VALUES ('Antwerp will hold several important elections in 2024, including regional, federal, and European ones. Belgian nationals must vote, while EU and non-EU citizens must register.'),
       ('The European elections on June 9, 2024, will elect representatives to the European Parliament. Belgian nationals and resident EU citizens aged 16+ can vote, with non-Belgian EU citizens needing to register.');

INSERT INTO "flow" (flow_type, is_active, subtheme_id, name)
VALUES ('CIRCULAR', TRUE,  1, '2024 Elections Circular Flow'),
       ('CIRCULAR', TRUE,  2, 'European Elections Circular Flow');


INSERT INTO "statement" (flow_flow_id,statement)
VALUES (1,'Antwerp will hold several important elections in 2024, including regional, federal, and European ones. Belgian nationals must vote, while EU and non-EU citizens must register.'),
       (2,'The European elections on June 9, 2024, will elect representatives to the European Parliament. Belgian nationals and resident EU citizens aged 16+ can vote, with non-Belgian EU citizens needing to register.');


-- for first flow 2024 Elections Circular Flow
INSERT INTO "yes_no_question" (id, flow_flow_id, question_content)
VALUES
    (101, 1, 'Are you aware of the upcoming regional, federal, European, and municipal elections in Antwerp in 2024?'),
    (102, 1, 'Do you plan to participate in any of the upcoming elections in 2024?'),
    (103, 1, 'Do you feel that efforts to encourage young people to vote have been effective?'),
    (104, 1, 'Do you feel you have enough information about the candidates and their platforms to make an informed decision?'),
    (105, 2, 'Do you plan to participate in the upcoming European elections in 2024?'),
    (106, 2, 'Are you aware that 16 and 17-year-olds are eligible to vote in the European elections in Belgium for the first time?'),
    (107, 2, 'Do you feel that efforts to encourage young people to vote have been effective?'),
    (108, 2, 'Do you feel you have enough information about the different parliaments to make an informed decision?'),
    (109, 2, 'Do you think the European Union plays an important role in your daily life?'),
    (110, 2, 'Do you believe that your vote in the European elections can make a difference?'),
    (111, 2, 'Are you satisfied with the current representation of your country in the European Parliament?'),
    (112, 2, 'Do you think the European Union should have more power to address global issues such as climate change?'),
    (113, 2, 'Are you aware of the main issues being debated in the upcoming European elections?'),
    (114, 2, 'Do you think that more should be done to promote voter turnout in the European elections?'),
    (115, 2, 'Do you feel that the media provides adequate coverage of the European elections and their importance?'),
    (116, 2, 'Are you interested in learning more about the candidates running for the European Parliament?'),
    (117, 2, 'Do you think that young people’s interests are adequately represented in the European Parliament?'),
    (118, 2, 'Do you feel that the European Union effectively protects the rights of its citizens?');

INSERT INTO "open_question" (id, flow_flow_id, question_content)
VALUES
    (201, 1, 'What motivates you to participate in the elections?'),
    (202, 1, 'What factors might prevent you from participating in the elections?'),
    (203, 1, 'Where do you primarily get information about the upcoming elections?');

-- Uncomment and adjust the IDs as needed if you want to include these questions
--        (204, 2, 'What motivates you to participate in the elections?'),
--        (205, 2, 'What factors might prevent you from participating in the elections?'),
--        (206, 2, 'Where do you primarily get information about the upcoming elections?'),
--        (207, 2, 'What specific issues do you want the European Parliament to address?'),
--        (208, 2, 'How do you feel the European Union impacts your daily life?'),
--        (209, 2, 'What changes would you like to see in the way the European Union operates?'),
--        (210, 2, 'In what ways do you think the European Union could improve communication with its citizens?'),
--        (211, 2, 'What are your main concerns regarding the upcoming European elections?'),
--        (212, 2, 'How can the European Union better engage with young voters?'),
--        (213, 2, 'What sources do you trust the most for information about European politics?'),
--        (214, 2, 'How do you feel about the introduction of voting rights for 16 and 17-year-olds in the European elections?'),
--        (215, 2, 'What role do you think the European Parliament should play in global issues such as climate change and international security?'),
--        (216, 2, 'What improvements would you suggest for the European electoral process?');

INSERT INTO "scale_question" (id, flow_flow_id, question_content)
VALUES
    (301, 1, 'How well-informed do you feel about the upcoming elections?'),
    (302, 2, 'How confident are you in your understanding of the European Unions role and functions?'),
    (303, 2, 'How likely are you to vote in the upcoming European elections?');

-- Uncomment and adjust the IDs as needed if you want to include these questions
--        (304, 2, 'How satisfied are you with the information available about the European candidates and their platforms?'),
--        (305, 2, 'How effective do you believe the European Union is in addressing global challenges like climate change?'),
--        (306, 2, 'How important do you think the European elections are for the future of the European Union?');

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

-- Uncomment and adjust the IDs as needed if you want to include these options
--       (101, 304, 'Not satisfied at all'),
--       (102, 304, 'Slightly satisfied'),
--       (103, 304, 'Moderately satisfied'),
--       (104, 304, 'Very satisfied'),
--       (105, 304, 'Extremely satisfied'),

--       (101, 305, 'Not effective at all'),
--       (102, 305, 'Slightly effective'),
--       (103, 305, 'Moderately effective'),
--       (104, 305, 'Very effective'),
--       (105, 305, 'Extremely effective'),

--       (101, 306, 'Not important at all'),
--       (102, 306, 'Slightly important'),
--       (103, 306, 'Moderately important'),
--       (104, 306, 'Very important'),
--       (105, 306, 'Extremely important');

INSERT INTO "single_choice_question" (id, flow_flow_id, question_content)
VALUES
    (401, 1, 'Where do you primarily get information about the upcoming elections?'),
    (402, 2, 'Where do you primarily get information about the upcoming elections?');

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

INSERT INTO "multiple_choice_question" (id, flow_flow_id, question_content)
VALUES
    (501, 1, 'What motivates you to participate in the elections? (Select all that apply)'),
    (502, 1, 'What factors might prevent you from participating in the elections? (Select all that apply)'),
    (503, 1, 'What issues are most important to you in these elections?'),
    (504, 2, 'What motivates you to participate in the European elections? (Select all that apply)'),
    (505, 2, 'What factors might prevent you from participating in the European elections? (Select all that apply)'),
    (506, 2, 'What issues are most important to you in the European elections?');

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
