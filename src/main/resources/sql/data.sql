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
        'https://example.com/image1.jpg', 'Elections');

INSERT INTO "subtheme" (project_id, name, description)
VALUES (1, 'Elections 2024',
        'The Elections 2024 sub-theme focuses on increasing voter awareness and participation in the upcoming regional, federal, European, and municipal elections in Antwerp.'),
       (1, 'European Elections',
        'The European Elections sub-theme focuses on increasing voter awareness and participation in the European elections.');

INSERT INTO "statement" (statement)
VALUES ('Antwerp will hold several important elections in 2024, including regional, federal, and European ones. Belgian nationals must vote, while EU and non-EU citizens must register.'),
       ('The European elections on June 9, 2024, will elect representatives to the European Parliament. Belgian nationals and resident EU citizens aged 16+ can vote, with non-Belgian EU citizens needing to register.');

INSERT INTO "flow" (flow_type, is_active, statement_id, subtheme_id, name)
VALUES ('CIRCULAR', TRUE, 1, 1, '2024 Elections Circular Flow'),
       ('CIRCULAR', TRUE, 2, 2, 'European Elections Circular Flow');

-- for first flow 2024 Elections Circular Flow
INSERT INTO "yes_no_question" (id, flow_flow_id, question_content)
VALUES (1, 1,
        'Are you aware of the upcoming regional, federal, European, and municipal elections in Antwerp in 2024?'),
       (2, 1, 'Do you plan to participate in any of the upcoming elections in 2024?'),
       (3, 1, 'Do you feel that efforts to encourage young people to vote have been effective?'),
       (4, 1,
        'Do you feel you have enough information about the candidates and their platforms to make an informed decision?'),
       (5, 2, 'Do you plan to participate in the upcoming European elections in 2024?'),
       (6, 2,
        'Are you aware that 16 and 17-year-olds are eligible to vote in the European elections in Belgium for the first time?'),
       (7, 2, 'Do you feel that efforts to encourage young people to vote have been effective?'),
       (8, 2, 'Do you feel you have enough information about the different parliaments to make an informed decision?');

--for second flow European Elections Circular Flow
INSERT INTO "yes_no_question" (id, flow_flow_id, question_content)
VALUES (9, 2, 'Do you think the European Union plays an important role in your daily life?'),
       (10, 2, 'Do you believe that your vote in the European elections can make a difference?'),
       (11, 2, 'Are you satisfied with the current representation of your country in the European Parliament?'),
       (12, 2,
        'Do you think the European Union should have more power to address global issues such as climate change?'),
       (13, 2, 'Are you aware of the main issues being debated in the upcoming European elections?'),
       (14, 2, 'Do you think that more should be done to promote voter turnout in the European elections?'),
       (15, 2, 'Do you feel that the media provides adequate coverage of the European elections and their importance?'),
       (16, 2, 'Are you interested in learning more about the candidates running for the European Parliament?'),
       (17, 2, 'Do you think that young people’s interests are adequately represented in the European Parliament?'),
       (18, 2, 'Do you feel that the European Union effectively protects the rights of its citizens?');


INSERT INTO "open_question" (id, flow_flow_id, question_content)
VALUES (1, 1, 'What motivates you to participate in the elections?'),
       (2, 1, 'What factors might prevent you from participating in the elections?'),
       (3, 1, 'Where do you primarily get information about the upcoming elections?'),

       (4, 2, 'What motivates you to participate in the elections?'),
       (5, 2, 'What factors might prevent you from participating in the elections?'),
       (6, 2, 'Where do you primarily get information about the upcoming elections?'),
       (7, 2, 'What specific issues do you want the European Parliament to address?'),
       (8, 2, 'How do you feel the European Union impacts your daily life?'),
       (9, 2, 'What changes would you like to see in the way the European Union operates?'),
       (10, 2, 'In what ways do you think the European Union could improve communication with its citizens?'),
       (11, 2, 'What are your main concerns regarding the upcoming European elections?'),
       (12, 2, 'How can the European Union better engage with young voters?'),
       (13, 2, 'What sources do you trust the most for information about European politics?'),
       (14, 2,
        'How do you feel about the introduction of voting rights for 16 and 17-year-olds in the European elections?'),
       (15, 2,
        'What role do you think the European Parliament should play in global issues such as climate change and international security?'),
       (16, 2, 'What improvements would you suggest for the European electoral process?');


INSERT INTO "scale_question" (id, flow_flow_id, question_content)
VALUES (1, 1, 'How well-informed do you feel about the upcoming elections?'),
       (2, 2, 'How confident are you in your understanding of the European Unions role and functions?'),
       (3, 2, 'How likely are you to vote in the upcoming European elections?'),
       (4, 2,
        'How satisfied are you with the information available about the European candidates and their platforms?'),
       (5, 2,
        'How effective do you believe the European Union is in addressing global challenges like climate change?'),
       (6, 2, 'How important do you think the European elections are for the future of the European Union?');


INSERT INTO "scale_options" (option_number, question_id, option_text)
VALUES (1, 1, 'Not informed at all'),
       (2, 1, 'Little informed'),
       (3, 1, 'Moderately informed'),
       (4, 1, 'Well informed'),
       (5, 1, 'I know everything that is humanly possible to know about it'),

       (1, 2, 'Not confident at all'),
       (2, 2, 'Slightly confident'),
       (3, 2, 'Moderately confident'),
       (4, 2, 'Very confident'),
       (5, 2, 'Extremely confident'),

       (1, 3, 'Not likely at all'),
       (2, 3, 'Slightly likely'),
       (3, 3, 'Moderately likely'),
       (4, 3, 'Very likely'),
       (5, 3, 'Extremely likely'),

       (1, 4, 'Not satisfied at all'),
       (2, 4, 'Slightly satisfied'),
       (3, 4, 'Moderately satisfied'),
       (4, 4, 'Very satisfied'),
       (5, 4, 'Extremely satisfied'),

       (1, 5, 'Not effective at all'),
       (2, 5, 'Slightly effective'),
       (3, 5, 'Moderately effective'),
       (4, 5, 'Very effective'),
       (5, 5, 'Extremely effective'),

       (1, 6, 'Not important at all'),
       (2, 6, 'Slightly important'),
       (3, 6, 'Moderately important'),
       (4, 6, 'Very important'),
       (5, 6, 'Extremely important');


INSERT INTO "single_choice_question" (id, flow_flow_id, question_content)
values (98, 1, 'Where do you primarily get information about the upcoming elections?'),
       (99, 2, 'Where do you primarily get information about the upcoming elections?');

INSERT INTO "choice" (value)
VALUES ('Social media'),
       ('News websites'),
       ('Family/friends'),
       ('School/university'),
       ('Civic duty'),                     --5
       ('Influence on local/community decisions'),
       ('Influence on European policies'),
       ('Lack of interest'),               --8
       ('Lack of knowledge about candidates/issues'),
       ('Difficulty registering to vote'), --10
       ('Climate change/environment'),
       ('Economy/jobs'),
       ('Education'),
       ('Healthcare'),
       ('Immigration'),                    --15
       ('Social media'),
       ('News websites'),
       ('Family/friends'),
       ('School/university'),              --19
       ('Desire for change in European policies'), --for question id 4
       ('Belief in the importance of European unity'),
       ('Concern about specific European issues (e.g., climate change, immigration)'),
       ('Belief in the power of individual votes to make a difference'),
       ('Sense of civic duty or responsibility'),
       ('Desire to influence European decision-making'),
       ('Interest in specific European candidates or parties'), --26
       ('Lack of trust in the political system or candidates'), -- for multiple choice question id 5
       ('Feeling that my vote will not make a difference'),
       ('Disinterest or apathy towards European politics'),
       ('Difficulty in accessing polling stations'),
       ('Confusion or lack of information about voting procedures'),
       ('Personal or work commitments conflicting with election day'),
       ('Belief that others will adequately represent my views'), -- 33
       ('Climate change and environmental protection'), -- for multiple choice question id 6
       ('Economic stability and job creation'),
       ('Immigration and refugee policies'),
       ('Healthcare and public health initiatives'),
       ('Education and investment in human capital'),
       ('European Unions role in international relations and security'),
       ('Social justice and equality issues'); -- 40

INSERT INTO "single_choice_question_possible_choices" (possible_choices_id, single_choice_question_id)
VALUES (1, 98),
       (2, 98),
       (3, 98),
       (4, 98),
       (16, 99),
       (17, 99),
       (18, 99),
       (19, 99);


INSERT INTO "multiple_choice_question" (id, flow_flow_id, question_content)
VALUES (5, 1, 'What motivates you to participate in the elections? (Select all that apply)'),
       (6, 1, 'What factors might prevent you from participating in the elections? (Select all that apply)'),
       (7, 1, 'What issues are most important to you in these elections?');

INSERT INTO "multiple_choice_question" (id, flow_flow_id, question_content)
VALUES (8, 2, 'What motivates you to participate in the European elections? (Select all that apply)'),
       (9, 2, 'What factors might prevent you from participating in the European elections? (Select all that apply)'),
       (10, 2, 'What issues are most important to you in the European elections?');


INSERT INTO "multiple_choice_question_possible_choices" (multiple_choice_question_id, possible_choices_id)
VALUES (5, 5),
       (5, 6),
       (5, 7),
       (6, 8),
       (6, 9),
       (6, 10),
       (7, 11),
       (7, 12),
       (7, 13),
       (7, 14),
       (7, 15),
       (8, 20),
       (8, 21),
       (8, 22),
       (8, 23),
       (8, 24),
       (8, 25),
       (8, 26),
       (9, 27),
       (9, 28),
       (9, 29),
       (9, 30),
       (9, 31),
       (9, 32),
       (9, 33),
       (10,34),
       (10,35),
       (10,36),
       (10,37),
       (10,38),
       (10,39),
       (10,40);
