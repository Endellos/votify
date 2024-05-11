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
INSERT INTO "users" (first_name, last_name, username,
                     password, is_blocked, block_expiration_time, role, organization_id, dtype)
VALUES ('hamed', 'mahdavi', 'hamedAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE,
        null, 'ORG_ADMIN', 1, 'DISC_ORG_ADMIN'),
       ('Margarita', 'Stoyanova', 'margaritaAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa',
        FALSE, null, 'ORG_ADMIN', 2, 'DISC_ORG_ADMIN'),
       ('omar', 'hammad', 'omarAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', TRUE,
        '2024/04/15 3:45 PM', 'ORG_ADMIN', 3, 'DISC_ORG_ADMIN'),
       ('josiane', 'popa', 'josiAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE,
        null, 'ORG_ADMIN', 4, 'DISC_ORG_ADMIN'),
       ('Leonid', 'romaniukha', 'leoAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE,
        null, 'ORG_ADMIN', 6, 'DISC_ORG_ADMIN'),
       ('artem', 'diakunchak', 'artemAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE,
        null, 'ORG_ADMIN', 5, 'DISC_ORG_ADMIN');

INSERT INTO project (deadline, project_status, start_data, organization_id, description, image_url, name)
VALUES ('2024-06-30', 'ONGOING', '2024-04-15', 1,
        'Coordination and oversight of the upcoming local elections, including volunteer training and voter registration drives.',
        'https://example.com/image1.jpg', 'Elections'),
       ('2024-07-31', 'ONGOING', '2024-05-01', 2,
        'Overhaul and modernization of the central library, focusing on infrastructure improvements and enhanced digital services.',
        'https://example.com/image2.jpg', 'Renovations'),
       ('2024-08-15', 'ONGOING', '2024-06-01', 3,
        'A series of workshops and events aimed at boosting student engagement and leadership skills across the campus.',
        'https://example.com/image3.jpg', 'Student Activities'),
       ('2024-09-01', 'ONGOING', '2024-06-20', 4,
        'Development of a new green space in the community, including planting trees and setting up recreational facilities.',
        'https://example.com/image4.jpg', 'Community Park'),
       ('2024-10-15', 'ONGOING', '2024-07-05', 5,
        'Implementation of a new IT system to streamline operations and improve data security for a mid-sized enterprise.',
        'https://example.com/image5.jpg', 'System Upgrade'),
       ('2024-12-20', 'ONGOING', '2024-08-10', 6,
        'Organizing an international conference on climate change, featuring global experts and multiple interactive sessions.',
        'https://example.com/image6.jpg', 'Climate Conference'),
       ('2025-01-31', 'ONGOING', '2024-09-01', 7,
        'Launching a new marketing campaign aimed at promoting eco-friendly packaging solutions to local businesses.',
        'https://example.com/image7.jpg', 'Eco-Packaging Initiative'),
       ('2025-03-30', 'ONGOING', '2024-10-15', 7,
        'Establishing a mentorship program to support young entrepreneurs, including workshops and networking events.',
        'https://example.com/image8.jpg', 'Youth Mentorship Program');


INSERT INTO subtheme (project_id, description, name)
VALUES (1, 'Training sessions for polling station staff to ensure procedural consistency and compliance.',
        'Staff Training'),
       (1,
        'Public awareness campaign to increase voter turnout, focusing on social media and local media partnerships.',
        'Voter Awareness'),
       (1, 'Technology integration to streamline voting processes and improve accuracy in vote counting.',
        'Tech in Voting'),

       (2,
        'Structural assessments and renovations of the existing library facilities to ensure safety and compliance with modern standards.',
        'Structural Renovations'),
       (2, 'Introduction of digital kiosks and online portals to enhance user experience and accessibility.',
        'Digital Enhancement'),
       (2, 'Community workshops to gather input on library services and foster local engagement.',
        'Community Engagement'),

       (3, 'Leadership training seminars aimed at developing critical thinking and decision-making skills.',
        'Leadership Training'),
       (3, 'Cultural festivals to celebrate diversity on campus and enhance student interactions.',
        'Cultural Celebrations'),
       (3, 'Career fairs to connect students with potential employers and internship opportunities.', 'Career Fair'),

       (4, 'Design and development of walking trails and bike paths to promote healthy living.', 'Trails and Paths'),
       (4, 'Children’s play areas with safety and environmentally friendly materials.', 'Play Areas'),
       (4, 'Community gardening areas to encourage local food production and sustainability.', 'Community Gardens'),

       (5, 'Upgrade of server hardware to support increased data demands and enhance performance.', 'Hardware Upgrade'),
       (5, 'Development of a comprehensive cybersecurity framework to protect sensitive information.',
        'Cybersecurity Improvements'),
       (5, 'Training for staff on new software tools and IT best practices to ensure smooth transition and adoption.',
        'Staff IT Training'),

       (6, 'Workshop series on the impacts of global warming and strategies for mitigation and adaptation.',
        'Global Warming Workshops'),
       (6, 'Panel discussions with international leaders in climate policy and sustainable practices.',
        'Policy Discussions'),
       (6, 'Innovative exhibitions showcasing sustainable technologies and their applications in the real world.',
        'Sustainable Tech Expo'),

       (7,
        'Educational programs targeted at small and medium business owners to explain the benefits of switching to eco-friendly packaging.',
        'SMB Education'),
       (7, 'Partnerships with local manufacturers to develop affordable sustainable packaging options.',
        'Manufacturer Partnerships'),
       (7,
        'Public relations campaign to promote success stories from businesses that have transitioned to green solutions.',
        'Success Stories'),

       (8,
        'Series of networking events with industry professionals aimed at providing insights and opportunities to young entrepreneurs.',
        'Networking Events'),
       (8, 'Development of a digital platform for ongoing support and learning for program participants.',
        'Digital Support Platform'),
       (8, 'Case study sessions where successful entrepreneurs share their journeys and lessons learned.',
        'Entrepreneurial Case Studies');


INSERT INTO installation (organization_id, location, city, country)
VALUES (1, 'SCHOOL', 'Brussels', 'Belgium'),
       (2, 'UNIVERSITY', 'Antwerp', 'Belgium'),
       (3, 'COMPANY', 'Ghent', 'Belgium'),
       (4, 'LIBRARY', 'Bruges', 'Belgium'),
       (5, 'HOSPITAL', 'Liege', 'Belgium'),
       (6, 'SPORTS_CENTER', 'Namur', 'Belgium'),
       (7, 'OTHER', 'Leuven', 'Belgium'),
       (1, 'OFFICE', 'Mons', 'Belgium'),
       (2, 'UNIVERSITY', 'Charleroi', 'Belgium'),
       (3, 'COMPANY', 'Mechelen', 'Belgium'),
       (4, 'OTHER', 'Lisbon', 'Portugal'),
       (5, 'HOSPITAL', 'Porto', 'Portugal'),
       (6, 'SPORTS_CENTER', 'Coimbra', 'Portugal'),
       (7, 'OFFICE', 'Faro', 'Portugal'),
       (1, 'SCHOOL', 'Funchal', 'Portugal'),
       (2, 'UNIVERSITY', 'Aveiro', 'Portugal'),
       (3, 'COMPANY', 'Braga', 'Portugal'),
       (4, 'LIBRARY', 'Faro', 'Portugal'),
       (5, 'HOSPITAL', 'Setubal', 'Portugal'),
       (6, 'SPORTS_CENTER', 'Evora', 'Portugal'),
       (4, 'OFFICE', 'Ljubljana', 'Slovenia'),
       (5, 'HOSPITAL', 'Maribor', 'Slovenia'),
       (6, 'SPORTS_CENTER', 'Celje', 'Slovenia'),
       (7, 'LIBRARY', 'Kranj', 'Slovenia'),
       (1, 'SCHOOL', 'Velenje', 'Slovenia'),
       (2, 'UNIVERSITY', 'Koper', 'Slovenia'),
       (3, 'COMPANY', 'Novo Mesto', 'Slovenia'),
       (4, 'OFFICE', 'Ptuj', 'Slovenia'),
       (5, 'HOSPITAL', 'Trbovlje', 'Slovenia'),
       (6, 'SPORTS_CENTER', 'Nova Gorica', 'Slovenia'),
       (6, 'OFFICE', 'EXTRA CITY', 'Slovenia');

INSERT INTO notes (age, education_level, martial_status, text)
VALUES (25, 'BACHELOR', 'SINGLE',
        'The participant showed a strong interest in the Elections project, particularly in the voter registration drives.'),
       (30, 'MASTERS', 'MARRIED',
        'During the Renovations project session, the participant expressed appreciation for the digital enhancements planned for the library facilities.'),
       (35, 'PHD', 'SINGLE',
        'The participant engaged deeply with the topic of Student Activities, suggesting additional workshops focusing on career development for students.'),
       (28, 'GRADUATE', 'DIVORCED',
        'In the Community Park project discussion, the participant raised concerns about the accessibility of the proposed recreational facilities for people with disabilities.'),
       (32, 'CERTIFICATE', 'MARRIED',
        'The participant provided valuable feedback on the System Upgrade project, emphasizing the importance of robust cybersecurity measures in the new IT system.'),
       (27, 'BACHELOR', 'SINGLE',
        'During the Climate Conference session, the participant expressed interest in attending panel discussions on sustainable technologies.'),
       (33, 'MASTERS', 'SINGLE',
        'The participant showed enthusiasm for the Eco-Packaging Initiative, suggesting partnerships with local manufacturers to develop eco-friendly packaging materials.');


INSERT Into "token" (token, facilitator_id, expiration_timestamp)
VALUES ('5249e9f5-de84-4356-b931-333da8831a01', 1, '2025-01-01 12:00:00');

INSERT INTO Flow (name, flow_type, subtheme_id, is_active)
VALUES ('name1', 1, 1, true),
       ('name2', 1, 1, true),
       ('name3', 1, 1, true);


INSERT INTO installation_flows (installation_id, flows_id)
VALUES (1, 1),
       (1, 2),
       (1, 3);

INSERT INTO interaction_session(end_time, installation_id, start_time, notes_id)
values ('2024-07-15 12:07:03',1,'2024-07-15 12:01:03',7)


