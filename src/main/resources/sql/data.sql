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

INSERT INTO "flow" (flow_type, is_active, subtheme_id, name)
VALUES ('CIRCULAR', TRUE,  1, '2024 Elections Circular Flow'),
       ('CIRCULAR', TRUE,  2, 'European Elections Circular Flow');


INSERT INTO "statement" (flow_flow_id,statement)
VALUES (1,'Antwerp will hold several important elections in 2024, including regional, federal, and European ones. Belgian nationals must vote, while EU and non-EU citizens must register.'),
       (2,'The European elections on June 9, 2024, will elect representatives to the European Parliament. Belgian nationals and resident EU citizens aged 16+ can vote, with non-Belgian EU citizens needing to register.');


-- for first flow 2024 Elections Circular Flow
INSERT INTO "yes_no_question" (id, flow_flow_id, question_content)
VALUES (101, 1,
        'Are you aware of the upcoming regional, federal, European, and municipal elections in Antwerp in 2024?'),
       (102, 1, 'Do you plan to participate in any of the upcoming elections in 2024?'),
       (103, 1, 'Do you feel that efforts to encourage young people to vote have been effective?'),
       (104, 1,
        'Do you feel you have enough information about the candidates and their platforms to make an informed decision?'),
       (105, 2, 'Do you plan to participate in the upcoming European elections in 2024?'),
       (106, 2,
        'Are you aware that 16 and 17-year-olds are eligible to vote in the European elections in Belgium for the first time?'),
       (107, 2, 'Do you feel that efforts to encourage young people to vote have been effective?'),
       (108, 2, 'Do you feel you have enough information about the different parliaments to make an informed decision?');

--for second flow European Elections Circular Flow
INSERT INTO "yes_no_question" (id, flow_flow_id, question_content)
VALUES (109, 2, 'Do you think the European Union plays an important role in your daily life?'),
       (110, 2, 'Do you believe that your vote in the European elections can make a difference?'),
       (111, 2, 'Are you satisfied with the current representation of your country in the European Parliament?'),
       (112, 2,
        'Do you think the European Union should have more power to address global issues such as climate change?'),
       (113, 2, 'Are you aware of the main issues being debated in the upcoming European elections?'),
       (114, 2, 'Do you think that more should be done to promote voter turnout in the European elections?'),
       (115, 2, 'Do you feel that the media provides adequate coverage of the European elections and their importance?'),
       (116, 2, 'Are you interested in learning more about the candidates running for the European Parliament?'),
       (117, 2, 'Do you think that young people’s interests are adequately represented in the European Parliament?'),
       (118, 2, 'Do you feel that the European Union effectively protects the rights of its citizens?');


INSERT INTO "open_question" (id, flow_flow_id, question_content)
VALUES (101, 1, 'What motivates you to participate in the elections?'),
       (102, 1, 'What factors might prevent you from participating in the elections?'),
       (103, 1, 'Where do you primarily get information about the upcoming elections?'),

       (104, 2, 'What motivates you to participate in the elections?'),
       (105, 2, 'What factors might prevent you from participating in the elections?'),
       (106, 2, 'Where do you primarily get information about the upcoming elections?'),
       (107, 2, 'What specific issues do you want the European Parliament to address?'),
       (108, 2, 'How do you feel the European Union impacts your daily life?'),
       (109, 2, 'What changes would you like to see in the way the European Union operates?'),
       (110, 2, 'In what ways do you think the European Union could improve communication with its citizens?'),
       (111, 2, 'What are your main concerns regarding the upcoming European elections?'),
       (112, 2, 'How can the European Union better engage with young voters?'),
       (113, 2, 'What sources do you trust the most for information about European politics?'),
       (114, 2,
        'How do you feel about the introduction of voting rights for 16 and 17-year-olds in the European elections?'),
       (115, 2,
        'What role do you think the European Parliament should play in global issues such as climate change and international security?'),
       (116, 2, 'What improvements would you suggest for the European electoral process?');


INSERT INTO "scale_question" (id, flow_flow_id, question_content)
VALUES (101, 1, 'How well-informed do you feel about the upcoming elections?'),
       (102, 2, 'How confident are you in your understanding of the European Unions role and functions?'),
       (103, 2, 'How likely are you to vote in the upcoming European elections?'),
       (104, 2,
        'How satisfied are you with the information available about the European candidates and their platforms?'),
       (105, 2,
        'How effective do you believe the European Union is in addressing global challenges like climate change?'),
       (106, 2, 'How important do you think the European elections are for the future of the European Union?');


INSERT INTO "scale_options" (option_number, question_id, option_text)
VALUES (101, 101, 'Not informed at all'),
       (102, 101, 'Little informed'),
       (103, 101, 'Moderately informed'),
       (104, 101, 'Well informed'),
       (105, 101, 'I know everything that is humanly possible to know about it'),

       (101, 102, 'Not confident at all'),
       (102, 102, 'Slightly confident'),
       (103, 102, 'Moderately confident'),
       (104, 102, 'Very confident'),
       (105, 102, 'Extremely confident'),

       (101, 103, 'Not likely at all'),
       (102, 103, 'Slightly likely'),
       (103, 103, 'Moderately likely'),
       (104, 103, 'Very likely'),
       (105, 103, 'Extremely likely'),

       (101, 104, 'Not satisfied at all'),
       (102, 104, 'Slightly satisfied'),
       (103, 104, 'Moderately satisfied'),
       (104, 104, 'Very satisfied'),
       (105, 104, 'Extremely satisfied'),

       (101, 105, 'Not effective at all'),
       (102, 105, 'Slightly effective'),
       (103, 105, 'Moderately effective'),
       (104, 105, 'Very effective'),
       (105, 105, 'Extremely effective'),

       (101, 106, 'Not important at all'),
       (102, 106, 'Slightly important'),
       (103, 106, 'Moderately important'),
       (104, 106, 'Very important'),
       (105, 106, 'Extremely important');


INSERT INTO "single_choice_question" (id, flow_flow_id, question_content)
values (98, 1, 'Where do you primarily get information about the upcoming elections?'),
       (99, 2, 'Where do you primarily get information about the upcoming elections?');

INSERT INTO "choice" (id, value)
VALUES (101,'Social media'),
       (102,'News websites'),
       (103,'Family/friends'),
       (104,'School/university'),
       (105,'Civic duty'),                     --5
       (106,'Influence on local/community decisions'),
       (107,'Influence on European policies'),
       (108,'Lack of interest'),               --8
       (109,'Lack of knowledge about candidates/issues'),
       (110,'Difficulty registering to vote'), --10
       (111, 'Climate change/environment'),
       (112, 'Economy/jobs'),
       (113, 'Education'),
       (114, 'Healthcare'),
       (115, 'Immigration'),                    --15
       (116, 'Social media'),
       (117, 'News websites'),
       (118, 'Family/friends'),
       (119, 'School/university'),              --19
       (120, 'Desire for change in European policies'), --for question id 4
       (121, 'Belief in the importance of European unity'),
       (122, 'Concern about specific European issues (e.g., climate change, immigration)'),
       (123, 'Belief in the power of individual votes to make a difference'),
       (124, 'Sense of civic duty or responsibility'),
       (125, 'Desire to influence European decision-making'),
       (126, 'Interest in specific European candidates or parties'), --26
       (127, 'Lack of trust in the political system or candidates'), -- for multiple choice question id 5
       (128, 'Feeling that my vote will not make a difference'),
       (129, 'Disinterest or apathy towards European politics'),
       (130, 'Difficulty in accessing polling stations'),
       (131, 'Confusion or lack of information about voting procedures'),
       (132, 'Personal or work commitments conflicting with election day'),
       (133, 'Belief that others will adequately represent my views'), -- 33
       (134, 'Climate change and environmental protection'), -- for multiple choice question id 6
       (135, 'Economic stability and job creation'),
       (136, 'Immigration and refugee policies'),
       (137, 'Healthcare and public health initiatives'),
       (138, 'Education and investment in human capital'),
       (139, 'European Unions role in international relations and security'),
       (140, 'Social justice and equality issues'); -- 40

INSERT INTO "single_choice_question_possible_choices" (possible_choices_id, single_choice_question_id)
VALUES (101, 98),
       (102, 98),
       (103, 98),
       (104, 98),
       (116, 99),
       (117, 99),
       (118, 99),
       (119, 99);


INSERT INTO "multiple_choice_question" (id, flow_flow_id, question_content)
VALUES (105, 1, 'What motivates you to participate in the elections? (Select all that apply)'),
       (106, 1, 'What factors might prevent you from participating in the elections? (Select all that apply)'),
       (107, 1, 'What issues are most important to you in these elections?');

INSERT INTO "multiple_choice_question" (id, flow_flow_id, question_content)
VALUES (108, 2, 'What motivates you to participate in the European elections? (Select all that apply)'),
       (109, 2, 'What factors might prevent you from participating in the European elections? (Select all that apply)'),
       (110, 2, 'What issues are most important to you in the European elections?');


INSERT INTO "multiple_choice_question_possible_choices" (multiple_choice_question_id, possible_choices_id)
VALUES (105, 105),
       (105, 106),
       (105, 107),
       (106, 108),
       (106, 109),
       (106, 110),
       (107, 111),
       (107, 112),
       (107, 113),
       (107, 114),
       (107, 115),
       (108, 120),
       (108, 121),
       (108, 122),
       (108, 123),
       (108, 124),
       (108, 125),
       (108, 126),
       (109, 127),
       (109, 128),
       (109, 129),
       (109, 130),
       (109, 131),
       (109, 132),
       (109, 133),
       (110,134),
       (110,135),
       (110,136),
       (110,137),
       (110,138),
       (110,139),
       (110,140);
