INSERT INTO "organization" (name, description, organization_type, is_blocked)
VALUES ('ABC Corporation', 'Technology solutions provider', 'TECHNOLOGY', FALSE),
       ('Green Earth Foundation', 'Environmental conservation organization', 'NONPROFIT', FALSE),
       ('Global Healthcare Initiative', 'Promoting healthcare access worldwide', 'NONPROFIT', FALSE),
       ('Creative Arts Society', 'Supporting local artists and creatives', 'NONPROFIT', FALSE),
       ('Tech Innovators Association', 'Fostering innovation in the tech industry', 'OTHER', FALSE),
       ('Educational Empowerment Foundation', 'Providing educational resources to underserved communities', 'NONPROFIT',
        FALSE),
       ('Community Builders Network', 'Facilitating community development projects', 'NONPROFIT', FALSE),
       ('Urban Renewal Corporation', 'Revitalizing urban areas through sustainable development', 'TECHNOLOGY', FALSE),
       ('Youth Empowerment Alliance', 'Empowering youth through education and skill-building programs', 'NONPROFIT',
        FALSE),
       ('Global Relief Organization', 'Providing humanitarian aid in crisis zones worldwide', 'NONPROFIT', FALSE);


INSERT INTO "users" (first_name, last_name, username, password, is_blocked, block_expiration_time, role, organization_id, dtype)
VALUES
    ('hamed', 'mahdavi', 'hamedAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE, null, 'ORG_ADMIN', 1, 'DISC_ORG_ADMIN'),
    ('Margarita', 'Stoyanova', 'MargaritaAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE, null, 'ORG_ADMIN', 2, 'DISC_ORG_ADMIN'),
    ('omar', 'hammad', 'omarAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', TRUE, '2024/10/15 3:45 PM', 'ORG_ADMIN', 3, 'DISC_ORG_ADMIN'),
    ('josiane', 'popa', 'josianeAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE, null, 'ORG_ADMIN', 4, 'DISC_ORG_ADMIN'),
    ('Leonid', 'romaniukha', 'LeonidAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE, null, 'ORG_ADMIN', 6, 'DISC_ORG_ADMIN'),
    ('Facilitator', '1', 'Facilitator1Admin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE, null, 'ORG_ADMIN', 6, 'DISC_ORG_ADMIN'),
    ('artem', 'diakunchak', 'artemAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE, null, 'ORG_ADMIN', 5, 'DISC_ORG_ADMIN'),
    ('Alice', 'Johnson', 'AliceAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE, null, 'ORG_ADMIN', 3, 'DISC_ORG_ADMIN');
--     ('Bob', 'Smith', 'BobAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE, null, 'ORG_ADMIN', 7, 'DISC_ORG_ADMIN'),
--     ('Carmen', 'Lopez', 'CarmenAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE, null, 'ORG_ADMIN', 8, 'DISC_ORG_ADMIN'),
--     ('David', 'Nguyen', 'DavidAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE, null, 'ORG_ADMIN', 9, 'DISC_ORG_ADMIN'),
--     ('Elena', 'Sato', 'ElenaAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE, null, 'ORG_ADMIN', 10, 'DISC_ORG_ADMIN'),
--     ('Faisal', 'Khan', 'FaisalAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE, null, 'ORG_ADMIN', 1, 'DISC_ORG_ADMIN'),
--     ('Grace', 'OConnor', 'GraceAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE, null, 'ORG_ADMIN', 2, 'DISC_ORG_ADMIN'),
--     ('Hiro', 'Tanaka', 'HiroAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE, null, 'ORG_ADMIN', 3, 'DISC_ORG_ADMIN'),
--     ('Isabella', 'Martinez', 'IsabellaAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE, null, 'ORG_ADMIN', 4, 'DISC_ORG_ADMIN'),
--     ('Jake', 'Zhang', 'JakeAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE, null, 'ORG_ADMIN', 5, 'DISC_ORG_ADMIN');




-- Projects for ABC Corporation (ID 1)
INSERT INTO project (deadline, project_status, start_data, organization_id, description, image_url, name)
VALUES
    ('2024-06-30', 1, '2024-04-15', 1, 'Developing new AI-driven technology solutions.', 'https://example.com/image1.jpg', 'AI Innovations'),
    ('2024-07-31', 2, '2024-05-01', 1, 'Implementing secure cloud storage solutions.', 'https://example.com/image2.jpg', 'Cloud Security'),
    ('2024-08-15', 0, '2024-06-01', 1, 'Creating a collaborative tech innovation hub.', 'https://example.com/image3.jpg', 'Tech Hub Creation'),
    ('2024-08-15', 0, '2024-06-01', 1, 'Enhancing user experience for software products.', 'https://example.com/image4.jpg', 'UX Enhancement'),
    ('2024-08-15', 0, '2024-06-01', 1, 'Launching an IoT for smart home systems.', 'https://example.com/image5.jpg', 'Smart Home IoT'),
    ('2024-08-15', 0, '2024-06-01', 1, 'Developing cybersecurity training for businesses.', 'https://example.com/image6.jpg', 'Cybersecurity Training'),
    ('2024-08-15', 0, '2024-06-01', 1, 'Upgrading data analytics platforms.', 'https://example.com/image7.jpg', 'Data Analytics Upgrade');

-- Projects for Green Earth Foundation (ID 2)
INSERT INTO project (deadline, project_status, start_data, organization_id, description, image_url, name)
VALUES
    ('2024-06-30', 1, '2024-04-15', 2, 'Restoration of coral reefs in coastal areas.', 'https://example.com/image8.jpg', 'Coral Reef Restoration'),
    ('2024-07-31', 2, '2024-05-01', 2, 'Launching a campaign for reducing plastic use.', 'https://example.com/image9.jpg', 'Reduce Plastic Campaign'),
    ('2024-08-15', 0, '2024-06-01', 2, 'Educational program on biodiversity conservation.', 'https://example.com/image10.jpg', 'Biodiversity Education'),
    ('2024-08-15', 0, '2024-06-01', 2, 'Afforestation project in urban areas.', 'https://example.com/image11.jpg', 'Urban Afforestation'),
    ('2024-08-15', 0, '2024-06-01', 2, 'Sustainable agriculture techniques workshop.', 'https://example.com/image12.jpg', 'Sustainable Agriculture'),
    ('2024-08-15', 0, '2024-06-01', 2, 'Wildlife conservation and tracking initiative.', 'https://example.com/image13.jpg', 'Wildlife Conservation'),
    ('2024-08-15', 0, '2024-06-01', 2, 'Community recycling and waste management program.', 'https://example.com/image14.jpg', 'Community Recycling');


INSERT INTO project (deadline, project_status, start_data, organization_id, description, image_url, name)
VALUES
    ('2024-06-30', 1, '2024-04-15', 3, 'Expanding mobile health clinics in remote areas.', 'https://example.com/image15.jpg', 'Mobile Health Expansion'),
    ('2024-07-31', 2, '2024-05-01', 3, 'Training program for emergency medical responders.', 'https://example.com/image16.jpg', 'Emergency Response Training'),
    ('2024-08-15', 0, '2024-06-01', 3, 'Developing telemedicine services for underserved populations.', 'https://example.com/image17.jpg', 'Telemedicine Services'),
    ('2024-08-15', 0, '2024-06-01', 3, 'Partnership for affordable drug distribution.', 'https://example.com/image18.jpg', 'Affordable Drug Access'),
    ('2024-08-15', 0, '2024-06-01', 3, 'Awareness campaign for mental health and wellness.', 'https://example.com/image19.jpg', 'Mental Health Awareness'),
    ('2024-08-15', 0, '2024-06-01', 3, 'Initiative to improve maternal and child health.', 'https://example.com/image20.jpg', 'Maternal Health Improvement'),
    ('2024-08-15', 0, '2024-06-01', 3, 'Healthcare infrastructure development in developing countries.', 'https://example.com/image21.jpg', 'Healthcare Infrastructure');


INSERT INTO project (deadline, project_status, start_data, organization_id, description, image_url, name)
VALUES
    ('2024-06-30', 1, '2024-04-15', 4, 'Grant program for emerging artists.', 'https://example.com/image22.jpg', 'Emerging Artist Grants'),
    ('2024-07-31', 2, '2024-05-01', 4, 'Community mural projects in urban neighborhoods.', 'https://example.com/image23.jpg', 'Urban Murals Project'),
    ('2024-08-15', 0, '2024-06-01', 4, 'Art therapy workshops for mental health.', 'https://example.com/image24.jpg', 'Art Therapy Workshops'),
    ('2024-08-15', 0, '2024-06-01', 4, 'International art exchange program.', 'https://example.com/image25.jpg', 'Art Exchange Program'),
    ('2024-08-15', 0, '2024-06-01', 4, 'Art education initiatives in schools.', 'https://example.com/image26.jpg', 'School Art Education'),
    ('2024-08-15', 0, '2024-06-01', 4, 'Digital art and media exhibition.', 'https://example.com/image27.jpg', 'Digital Art Exhibition'),
    ('2024-08-15', 0, '2024-06-01', 4, 'Sponsorship for art festivals and events.', 'https://example.com/image28.jpg', 'Art Festival Sponsorship');


INSERT INTO project (deadline, project_status, start_data, organization_id, description, image_url, name)
VALUES
    ('2024-06-30', 1, '2024-04-15', 5, 'Startup accelerator program for new tech companies.', 'https://example.com/image29.jpg', 'Startup Accelerator'),
    ('2024-07-31', 2, '2024-05-01', 5, 'Annual tech innovation awards.', 'https://example.com/image30.jpg', 'Innovation Awards'),
    ('2024-08-15', 0, '2024-06-01', 5, 'Hackathon for developing smart city solutions.', 'https://example.com/image31.jpg', 'Smart City Hackathon'),
    ('2024-08-15', 0, '2024-06-01', 5, 'Incubator program for AI startups.', 'https://example.com/image32.jpg', 'AI Incubator Program'),
    ('2024-08-15', 0, '2024-06-01', 5, 'Workshops on blockchain technology applications.', 'https://example.com/image33.jpg', 'Blockchain Workshops'),
    ('2024-08-15', 0, '2024-06-01', 5, 'Symposium on ethics in technology.', 'https://example.com/image34.jpg', 'Tech Ethics Symposium'),
    ('2024-08-15', 0, '2024-06-01', 5, 'Research on next-generation network technologies.', 'https://example.com/image35.jpg', 'Network Tech Research');


INSERT INTO project (deadline, project_status, start_data, organization_id, description, image_url, name)
VALUES
    ('2024-06-30', 1, '2024-04-15', 6, 'Building libraries in rural communities.', 'https://example.com/image36.jpg', 'Rural Libraries Initiative'),
    ('2024-07-31', 2, '2024-05-01', 6, 'Scholarship program for underprivileged students.', 'https://example.com/image37.jpg', 'Student Scholarships'),
    ('2024-08-15', 0, '2024-06-01', 6, 'Teacher training and development workshops.', 'https://example.com/image38.jpg', 'Teacher Training Program'),
    ('2024-08-15', 0, '2024-06-01', 6, 'Digital literacy courses for the elderly.', 'https://example.com/image39.jpg', 'Digital Literacy for Elderly'),
    ('2024-08-15', 0, '2024-06-01', 6, 'Summer coding camps for youth.', 'https://example.com/image40.jpg', 'Youth Coding Camp'),
    ('2024-08-15', 0, '2024-06-01', 6, 'Mobile educational units for remote learning.', 'https://example.com/image41.jpg', 'Mobile Learning Units'),
    ('2024-08-15', 0, '2024-06-01', 6, 'Initiatives to reduce school dropout rates.', 'https://example.com/image42.jpg', 'Dropout Reduction Initiative');

INSERT INTO project (deadline, project_status, start_data, organization_id, description, image_url, name)
VALUES
    ('2024-06-30', 1, '2024-04-15', 7, 'Community center development in underserved areas.', 'https://example.com/image43.jpg', 'Community Center Development'),
    ('2024-07-31', 2, '2024-05-01', 7, 'Workforce training programs for economic development.', 'https://example.com/image44.jpg', 'Workforce Training'),
    ('2024-08-15', 0, '2024-06-01', 7, 'Neighborhood beautification projects.', 'https://example.com/image45.jpg', 'Neighborhood Beautification'),
    ('2024-08-15', 0, '2024-06-01', 7, 'Affordable housing initiatives.', 'https://example.com/image46.jpg', 'Affordable Housing'),
    ('2024-08-15', 0, '2024-06-01', 7, 'Urban gardening and green spaces projects.', 'https://example.com/image47.jpg', 'Urban Gardening'),
    ('2024-08-15', 0, '2024-06-01', 7, 'Support programs for local small businesses.', 'https://example.com/image48.jpg', 'Small Business Support'),
    ('2024-08-15', 0, '2024-06-01', 7, 'Sustainable community planning workshops.', 'https://example.com/image49.jpg', 'Sustainable Planning Workshops');

INSERT INTO project (deadline, project_status, start_data, organization_id, description, image_url, name)
VALUES
    ('2024-06-30', 1, '2024-04-15', 8, 'Revitalizing old industrial areas into mixed-use developments.', 'https://example.com/image50.jpg', 'Industrial Area Revitalization'),
    ('2024-07-31', 2, '2024-05-01', 8, 'Smart city technology integrations.', 'https://example.com/image51.jpg', 'Smart City Integration'),
    ('2024-08-15', 0, '2024-06-01', 8, 'Eco-friendly public transportation solutions.', 'https://example.com/image52.jpg', 'Eco Transit Solutions'),
    ('2024-08-15', 0, '2024-06-01', 8, 'Green roofing and building projects.', 'https://example.com/image53.jpg', 'Green Building Projects'),
    ('2024-08-15', 0, '2024-06-01', 8, 'Urban water conservation systems.', 'https://example.com/image54.jpg', 'Water Conservation Systems'),
    ('2024-08-15', 0, '2024-06-01', 8, 'LED street lighting conversion projects.', 'https://example.com/image55.jpg', 'LED Street Lighting'),
    ('2024-08-15', 0, '2024-06-01', 8, 'Public spaces Wi-Fi accessibility projects.', 'https://example.com/image56.jpg', 'Public Wi-Fi Projects');


INSERT INTO project (deadline, project_status, start_data, organization_id, description, image_url, name)
VALUES
    ('2024-06-30', 1, '2024-04-15', 9, 'Leadership training programs for young adults.', 'https://example.com/image57.jpg', 'Youth Leadership Training'),
    ('2024-07-31', 2, '2024-05-01', 9, 'Mentorship programs linking youth with professionals.', 'https://example.com/image58.jpg', 'Professional Mentorship Program'),
    ('2024-08-15', 0, '2024-06-01', 9, 'Sports and recreation programs for team building.', 'https://example.com/image59.jpg', 'Sports Team Building'),
    ('2024-08-15', 0, '2024-06-01', 9, 'Entrepreneurship workshops for teenagers.', 'https://example.com/image60.jpg', 'Teen Entrepreneurship Workshop'),
    ('2024-08-15', 0, '2024-06-01', 9, 'Arts and culture engagement projects.', 'https://example.com/image61.jpg', 'Arts Engagement Project'),
    ('2024-08-15', 0, '2024-06-01', 9, 'Career guidance and educational counseling.', 'https://example.com/image62.jpg', 'Career Guidance Program'),
    ('2024-08-15', 0, '2024-06-01', 9, 'International youth exchange programs.', 'https://example.com/image63.jpg', 'Youth Exchange Program');


INSERT INTO project (deadline, project_status, start_data, organization_id, description, image_url, name)
VALUES
    ('2024-06-30', 1, '2024-04-15', 10, 'Emergency relief supplies to conflict zones.', 'https://example.com/image64.jpg', 'Conflict Zone Relief'),
    ('2024-07-31', 2, '2024-05-01', 10, 'Medical aid missions to disaster-struck areas.', 'https://example.com/image65.jpg', 'Disaster Medical Aid'),
    ('2024-08-15', 0, '2024-06-01', 10, 'Rebuilding schools in war-torn regions.', 'https://example.com/image66.jpg', 'School Rebuilding'),
    ('2024-08-15', 0, '2024-06-01', 10, 'Clean water projects in developing countries.', 'https://example.com/image67.jpg', 'Clean Water Projects'),
    ('2024-08-15', 0, '2024-06-01', 10, 'Vocational training for refugees.', 'https://example.com/image68.jpg', 'Refugee Vocational Training'),
    ('2024-08-15', 0, '2024-06-01', 10, 'Nutritional support programs for undernourished populations.', 'https://example.com/image69.jpg', 'Nutritional Support'),
    ('2024-08-15', 0, '2024-06-01', 10, 'Awareness campaigns on the impacts of climate change on vulnerable communities.', 'https://example.com/image70.jpg', 'Climate Impact Awareness');


ALTER TABLE installation
    DROP CONSTRAINT installation_location_check;

INSERT INTO installation (organization_id, location, city, country)
VALUES
    (1, 'SCHOOL', 'Antwerp', 'Belgium'),
    (1, 'UNIVERSITY', 'Brussels', 'Belgium'),
    (1, 'COMPANY', 'Ghent', 'Belgium'),
    (1, 'SCHOOL', 'Leuven', 'Belgium'),
    (1, 'UNIVERSITY', 'Bruges', 'Belgium'),
    (2, 'HOSPITAL', 'Paris', 'France'),
    (2, 'HOSPITAL', 'Marseille', 'France'),
    (2, 'OTHER', 'Lyon', 'France'),  -- Changed to OTHER
    (2, 'HOSPITAL', 'Nice', 'France'),
    (2, 'HOSPITAL', 'Toulouse', 'France'),
    (3, 'OTHER', 'Berlin', 'Germany'),  -- Changed to OTHER
    (3, 'OTHER', 'Hamburg', 'Germany'),  -- Changed to OTHER
    (3, 'OTHER', 'Munich', 'Germany'),  -- Changed to OTHER
    (3, 'OTHER', 'Cologne', 'Germany'),  -- Changed to OTHER
    (3, 'OTHER', 'Frankfurt', 'Germany'),  -- Changed to OTHER
    (4, 'OTHER', 'Rome', 'Italy'),  -- Changed to OTHER
    (4, 'OTHER', 'Milan', 'Italy'),  -- Changed to OTHER
    (4, 'OTHER', 'Venice', 'Italy'),  -- Changed to OTHER
    (4, 'OTHER', 'Florence', 'Italy'),  -- Changed to OTHER
    (4, 'OTHER', 'Naples', 'Italy'),  -- Changed to OTHER
    (5, 'OTHER', 'Tokyo', 'Japan'),  -- Changed to OTHER
    (5, 'OTHER', 'Osaka', 'Japan'),  -- Changed to OTHER
    (5, 'OTHER', 'Kyoto', 'Japan'),  -- Changed to OTHER
    (5, 'OTHER', 'Sapporo', 'Japan'),  -- Changed to OTHER
    (5, 'OTHER', 'Nagoya', 'Japan'),  -- Changed to OTHER
    (6, 'OTHER', 'New York City', 'United States'),  -- Changed to OTHER
    (6, 'OTHER', 'Los Angeles', 'United States'),  -- Changed to OTHER
    (6, 'OTHER', 'Chicago', 'United States'),  -- Changed to OTHER
    (6, 'OTHER', 'Houston', 'United States'),  -- Changed to OTHER
    (6, 'OTHER', 'Phoenix', 'United States'),  -- Changed to OTHER
    (7, 'OTHER', 'London', 'United Kingdom'),  -- Changed to OTHER
    (7, 'OTHER', 'Manchester', 'United Kingdom'),  -- Changed to OTHER
    (7, 'OTHER', 'Birmingham', 'United Kingdom'),  -- Changed to OTHER
    (7, 'OTHER', 'Glasgow', 'United Kingdom'),  -- Changed to OTHER
    (7, 'OTHER', 'Edinburgh', 'United Kingdom'),  -- Changed to OTHER
    (8, 'OTHER', 'Madrid', 'Spain'),  -- Changed to OTHER
    (8, 'OTHER', 'Barcelona', 'Spain'),  -- Changed to OTHER
    (8, 'OTHER', 'Valencia', 'Spain'),  -- Changed to OTHER
    (8, 'OTHER', 'Seville', 'Spain'),  -- Changed to OTHER
    (8, 'OTHER', 'Bilbao', 'Spain'),  -- Changed to OTHER
    (9, 'LIBRARY', 'Sydney', 'Australia'),
    (9, 'OTHER', 'Melbourne', 'Australia'),  -- Changed to OTHER
    (9, 'OTHER', 'Brisbane', 'Australia'),  -- Changed to OTHER
    (9, 'LIBRARY', 'Perth', 'Australia'),
    (9, 'OTHER', 'Adelaide', 'Australia'),  -- Changed to OTHER
    (10, 'OTHER', 'Toronto', 'Canada'),  -- Changed to OTHER
    (10, 'OTHER', 'Montreal', 'Canada'),  -- Changed to OTHER
    (10, 'OTHER', 'Vancouver', 'Canada'),  -- Changed to OTHER
    (10, 'OTHER', 'Calgary', 'Canada'),  -- Changed to OTHER
    (10, 'OTHER', 'Ottawa', 'Canada');  -- Changed to OTHER

--
INSERT INTO notes (age, education_level, martial_status, text)
VALUES (25, 1, 0,
        'Today, I attended a fascinating lecture on quantum mechanics. The professor made complex concepts seem simple, and I feel more inspired to pursue a career in physics.'),
       (30, 2, 1,
        'After years of hard work, I finally defended my doctoral thesis in psychology. The feeling of accomplishment is overwhelming.'),
       (35, 3, 2,
        'As a married student, balancing family life and studies can be challenging, but the support of my spouse keeps me motivated and focused.'),
       (28, 2, 0,
        'I am halfway through my MBA program and already feeling the benefits. The networking opportunities and real-world case studies are invaluable.'),
       (32, 3, 1,
        'Juggling part-time work and full-time studies is not easy, but it is teaching me valuable time management skills.'),
       (27, 1, 0,
        'Attending my first academic conference was eye-opening. I met experts in my field and gained insights that will shape my future research.'),
       (40, 4, 2,
        'Completing my second master’s degree while raising three kids is no small feat, but I am determined to set a good example for them.'),
       (22, 1, 0,
        'Being a freshman can be overwhelming, but I am excited about the opportunities ahead. Making new friends and exploring new subjects is exhilarating.'),
       (34, 3, 1,
        'The decision to pursue a Ph.D. was not easy, but I am passionate about advancing knowledge in my field.'),
       (29, 2, 0,
        'Taking a gap year to travel and volunteer abroad was the best decision I ever made. It broadened my horizons and gave me a new perspective on life.'),
-- Add more notes with different topics here
       (31, 3, 1,
        'The pressure to excel in academia can be intense, but it is important to remember to take breaks and prioritize self-care.'),
       (26, 2, 0,
        'As a returning student, I bring valuable life experience to the classroom. It is never too late to pursue your passion for learning.'),
       (33, 3, 1,
        'Attending a prestigious university comes with high expectations, but I am determined to rise to the challenge and make the most of this opportunity.'),
       (37, 4, 2,
        'Balancing work, family, and graduate studies is tough, but I am grateful for the support of my employer and loved ones.'),
       (24, 1, 0,
        'Studying abroad has been an incredible experience. I have learned so much about different cultures and made lifelong friends from around the world.'),
       (36, 3, 2,
        'Being a parent and a doctoral student is a balancing act, but seeing my children proud of my achievements makes it all worth it.'),
       (28, 2, 0,
        'Joining student clubs and organizations has enriched my college experience and helped me develop leadership skills.'),
       (32, 3, 1,
        'The research project I am working on is challenging, but I am excited about the potential impact it could have in my field.'),
       (27, 1, 0,
        'As a first-generation college student, navigating the higher education system can be daunting, but I am determined to succeed.'),
       (40, 4, 2,
        'After years of hard work, I have finally been accepted into medical school. The sacrifices were worth it for this moment.'),
       (22, 1, 0,
        'Living in a dormitory has its challenges, but I have made lifelong friends and unforgettable memories along the way.'),
       (34, 3, 1, 'Attending lectures by world-renowned scholars is one of the highlights of my graduate studies.'),
       (29, 2, 0, 'Studying computer science has opened up endless opportunities for me in the tech industry.'),
-- Add more notes with different topics here
       (31, 3, 1,
        'The support of my academic advisor has been instrumental in guiding me through my graduate studies.'),
       (26, 2, 0,
        'Balancing a part-time job and full-time studies is tough, but it is preparing me for the demands of the real world.'),
       (33, 3, 1,
        'As a teaching assistant, I enjoy mentoring undergraduates and helping them navigate their academic journey.'),
       (37, 4, 2,
        'Attending graduate school later in life has its challenges, but it is never too late to pursue your passion for learning.'),
       (24, 1, 0,
        'Studying literature has deepened my appreciation for the written word and broadened my understanding of the world around me.'),
       (36, 3, 2,
        'The sense of community at my university is incredible. I have found a support system of fellow students and faculty who inspire me every day.'),
       (28, 2, 0,
        'Interning at a local startup has given me hands-on experience and insight into the world of entrepreneurship.'),
       (32, 3, 1,
        'The friendships I have formed with my classmates are some of the most valuable connections I have made in graduate school.'),
       (27, 1, 0,
        'Studying abroad for a semester was a life-changing experience that opened my eyes to new cultures and ways of thinking.'),
       (40, 4, 2,
        'After years of research, I have finally published my first academic paper. It is a major milestone in my academic career.'),
       (22, 1, 0,
        'Attending university has allowed me to pursue my passion for art and creativity while gaining valuable skills for the future.'),
       (34, 3, 1,
        'As a research assistant, I am involved in groundbreaking projects that have the potential to shape the future of my field.'),
       (29, 2, 0,
        'Taking elective courses outside of my major has allowed me to explore new interests and broaden my academic horizons.');





INSERT INTO interaction_session (end_time, installation_id, notes_id, start_time)
VALUES ('2024-04-10 13:00:00', 1, 1, '2024-04-10 12:00:00'),
       ('2024-04-11 10:30:00', 2, 2, '2024-04-11 09:30:00'),
       ('2024-04-12 16:45:00', 3, 3, '2024-04-12 15:45:00'),
       ('2024-04-13 14:20:00', 4, 4, '2024-04-13 13:20:00'),
       ('2024-04-14 11:10:00', 5, 5, '2024-04-14 10:10:00'),
       ('2024-04-15 09:25:00', 6, 6, '2024-04-15 08:25:00'),
       ('2024-04-16 17:30:00', 7, 7, '2024-04-16 16:30:00'),
       ('2024-04-17 13:15:00', 8, 8, '2024-04-17 12:15:00'),
       ('2024-04-18 10:55:00', 9, 9, '2024-04-18 09:55:00'),
       ('2024-04-19 08:40:00', 10, 10, '2024-04-19 07:40:00'),
       ('2024-04-20 15:50:00', 11, 11, '2024-04-20 14:50:00'),
       ('2024-04-21 11:45:00', 12, 12, '2024-04-21 10:45:00'),
       ('2024-04-22 09:35:00', 13, 13, '2024-04-22 08:35:00'),
       ('2024-04-23 17:25:00', 14, 14, '2024-04-23 16:25:00'),
       ('2024-04-24 14:15:00', 15, 15, '2024-04-24 13:15:00'),
       ('2024-04-25 12:05:00', 16, 16, '2024-04-25 11:05:00'),
       ('2024-04-26 10:45:00', 17, 17, '2024-04-26 09:45:00'),
       ('2024-04-27 08:30:00', 18, 18, '2024-04-27 07:30:00'),
       ('2024-04-28 16:55:00', 19, 19, '2024-04-28 15:55:00'),
       ('2024-04-29 13:40:00', 20, 20, '2024-04-29 12:40:00'),
       ('2024-04-30 11:20:00', 21, 21, '2024-04-30 10:20:00'),
       ('2024-05-01 09:10:00', 22, 22, '2024-05-01 08:10:00'),
       ('2024-05-02 17:15:00', 23, 23, '2024-05-02 16:15:00'),
       ('2024-05-03 14:30:00', 24, 24, '2024-05-03 13:30:00'),
       ('2024-05-04 12:25:00', 25, 25, '2024-05-04 11:25:00'),
       ('2024-05-05 10:00:00', 26, 26, '2024-05-05 09:00:00'),
       ('2024-05-06 18:20:00', 27, 27, '2024-05-06 17:20:00'),
       ('2024-05-07 15:35:00', 28, 28, '2024-05-07 14:35:00'),
       ('2024-05-08 13:05:00', 29, 29, '2024-05-08 12:05:00'),
       ('2024-05-09 10:50:00', 30, 30, '2024-05-09 09:50:00');




--
INSERT Into "token" (token, facilitator_id, expiration_timestamp)
VALUES ('5249e9f5-de84-4356-b931-333da8831a01', 1, '2025-01-01 12:00:00');


--
--
INSERT INTO subtheme (project_id, description, name)
VALUES (1, 'Analyze customer feedback to identify areas for improvement in product design.',
        'Customer Feedback Analysis'),
       (1, 'Conduct market research to understand consumer preferences and trends.', 'Market Research'),
       (1, 'Develop strategies for increasing brand awareness and customer engagement on social media platforms.',
        'Social Media Marketing'),
       (2, 'Optimize website performance and search engine ranking through SEO techniques and keyword analysis.',
        'Search Engine Optimization (SEO)'),
       (2, 'Collaborate with cross-functional teams to define project requirements and milestones.',
        'Cross-functional Collaboration'),
       (2,
        'Implement agile project management methodologies to streamline development processes and improve project delivery timelines.',
        'Agile Project Management'),
       (3,
        'Evaluate the competitive landscape and industry trends to identify opportunities for innovation and differentiation.',
        'Competitive Analysis'),
       (3,
        'Develop and execute digital marketing campaigns across multiple channels, including social media, email, and display advertising.',
        'Digital Marketing Campaigns'),
       (3,
        'Create and maintain documentation, including user manuals and technical specifications, for internal and external stakeholders.',
        'Documentation Management'),
       (4, 'Monitor and analyze website traffic and user behavior using web analytics tools such as Google Analytics.',
        'Web Analytics'),
       (4, 'Develop training materials and conduct training sessions for internal teams on new products and features.',
        'Training and Development'),
       (4,
        'Coordinate with third-party vendors and service providers to integrate external APIs and services into the product ecosystem.',
        'Vendor Management'),
       (5,
        'Collaborate with design and engineering teams to prototype and iterate on new product concepts and features.',
        'Prototyping and Iteration'),
       (5, 'Implement data-driven decision-making processes to guide product development and feature prioritization.',
        'Data-driven Decision Making'),
       (5,
        'Develop and maintain relationships with key stakeholders, including customers, partners, and industry influencers.',
        'Stakeholder Relationship Management'),
       (6,
        'Monitor customer satisfaction metrics and feedback channels to identify areas for improvement in product quality and support services.',
        'Customer Satisfaction Monitoring'),
       (6,
        'Develop and execute go-to-market strategies for new product launches, including pricing, positioning, and promotional activities.',
        'Go-to-Market Strategy'),
       (6,
        'Analyze customer behavior and transaction data to identify patterns and trends that can inform marketing and product strategies.',
        'Customer Behavior Analysis'),
       (7, 'Design and implement user interface improvements to enhance the user experience of the mobile application.',
        'UI/UX Design'),
       (7, 'Create content for email marketing campaigns to promote new product launches and special offers.',
        'Email Marketing'),
       (7, 'Optimize website performance and search engine ranking through SEO techniques and keyword analysis.',
        'Search Engine Optimization (SEO)'),
       (8,
        'Conduct usability testing sessions to gather feedback and identify areas for improvement in product usability.',
        'Usability Testing'),
       (8,
        'Evaluate the competitive landscape and industry trends to identify opportunities for innovation and differentiation.',
        'Competitive Analysis'),
       (8,
        'Develop and execute digital marketing campaigns across multiple channels, including social media, email, and display advertising.',
        'Digital Marketing Campaigns'),
       (9, 'Provide technical support and troubleshooting assistance to customers via email, phone, and live chat.',
        'Technical Support'),
       (9,
        'Implement agile project management methodologies to streamline development processes and improve project delivery timelines.',
        'Agile Project Management'),
       (9, 'Conduct market research to understand consumer preferences and trends.', 'Market Research'),
       (10,
        'Coordinate with third-party vendors and service providers to integrate external APIs and services into the product ecosystem.',
        'Vendor Management'),
       (10,
        'Design and implement A/B tests to optimize website design, content, and user flows for improved conversion rates.',
        'A/B Testing'),
       (10,
        'Manage the product roadmap and prioritize feature development based on customer feedback and business objectives.',
        'Product Roadmap Management');



INSERT INTO Flow (name, flow_type, subtheme_id, is_active)
VALUES ('Customer Survey Flow', 1, 1, true),
       ('Market Research Flow', 1, 2, true),
       ('Social Media Engagement Flow', 1, 3, true),
       ('UI/UX Improvement Flow', 1, 4, true),
       ('Email Campaign Flow', 1, 5, true),
       ('SEO Optimization Flow', 1, 6, true),
       ('Cross-functional Collaboration Flow', 1, 7, true),
       ('Agile Project Management Flow', 1, 8, true),
       ('Technical Support Flow', 1, 9, true),
       ('Usability Testing Flow', 1, 10, true),
       ('Competitive Analysis Flow', 1, 11, true),
       ('Digital Marketing Campaign Flow', 1, 12, true),
       ('Documentation Management Flow', 1, 13, true),
       ('Sales Data Analysis Flow', 1, 14, true),
       ('A/B Testing Flow', 1, 15, true),
       ('Web Analytics Flow', 1, 16, true),
       ('Training and Development Flow', 1, 17, true),
       ('Vendor Management Flow', 1, 18, true),
       ('Product Roadmap Management Flow', 1, 19, true),
       ('User Research Flow', 1, 20, true),
       ('Prototyping and Iteration Flow', 1, 21, true),
       ('Data-driven Decision Making Flow', 1, 22, true),
       ('Stakeholder Relationship Management Flow', 1, 23, true),
       ('Risk Management Flow', 1, 24, true),
       ('Visual Content Creation Flow', 1, 25, true),
       ('Customer Satisfaction Monitoring Flow', 1, 26, true),
       ('Go-to-Market Strategy Flow', 1, 27, true),
       ('Customer Behavior Analysis Flow', 1, 28, true),
       ('User Onboarding and Retention Flow', 1, 29, true),
       ('Usability Studies and Heuristic Evaluation Flow', 1, 30, true);
---- Ensure all required columns exist in the yes_no_question table


-- INSERT INTO Flow (name, flow_type, subtheme_id, is_active)
-- VALUES
--     ('Product Feedback Collection Flow', 1, 1, true),
--     ('Industry Trends Analysis Flow', 1, 2, true),
--     ('Community Engagement Flow', 1, 3, true),
--     ('User Interface Optimization Flow', 1, 4, true),
--     ('Newsletter Distribution Flow', 1, 5, true),
--     ('Search Engine Ranking Enhancement Flow', 1, 6, true),
--     ('Interdepartmental Cooperation Flow', 1, 7, true),
--     ('Scrum Project Management Flow', 1, 8, true),
--     ('Customer Support Workflow', 1, 9, true),
--     ('User Experience Assessment Flow', 1, 10, true),
--     ('Market Competitor Evaluation Flow', 1, 11, true),
--     ('Online Marketing Campaign Flow', 1, 12, true),
--     ('Document Organization Flow', 1, 13, true),
--     ('Sales Performance Evaluation Flow', 1, 14, true),
--     ('Split Test Implementation Flow', 1, 15, true),
--     ('Website Traffic Monitoring Flow', 1, 16, true),
--     ('Employee Skill Development Flow', 1, 17, true),
--     ('Supplier Collaboration Management Flow', 1, 18, true),
--     ('Product Roadmap Planning Flow', 1, 19, true),
--     ('User Insight Research Flow', 1, 20, true),
--     ('Prototype Development and Testing Flow', 1, 21, true),
--     ('Data-driven Decision Support System Flow', 1, 22, true),
--     ('Stakeholder Engagement Strategy Flow', 1, 23, true),
--     ('Risk Identification and Management Flow', 1, 24, true),
--     ('Visual Branding Content Creation Flow', 1, 25, true),
--     ('Customer Experience Evaluation Flow', 1, 26, true),
--     ('Market Entry Strategy Development Flow', 1, 27, true),
--     ('Consumer Behavior Analysis Flow', 1, 28, true),
--     ('User Onboarding Optimization Flow', 1, 29, true),
--     ('Usability Testing and Evaluation Flow', 1, 30, true);
--
--
-- INSERT INTO Flow (name, flow_type, subtheme_id, is_active)
-- VALUES
--     ('Customer Feedback Analysis Flow', 1, 1, true),
--     ('Industry Analysis and Insights Flow', 1, 2, true),
--     ('Social Media Interaction Flow', 1, 3, true),
--     ('User Experience Enhancement Flow', 1, 4, true),
--     ('Email Marketing Flow', 1, 5, true),
--     ('Search Engine Optimization Enhancement Flow', 1, 6, true),
--     ('Interdepartmental Communication Flow', 1, 7, true),
--     ('Agile Development Workflow', 1, 8, true),
--     ('Technical Assistance Workflow', 1, 9, true),
--     ('Usability Evaluation Process Flow', 1, 10, true),
--     ('Competitor Intelligence Flow', 1, 11, true),
--     ('Digital Advertising Optimization Flow', 1, 12, true),
--     ('Document Management System Flow', 1, 13, true),
--     ('Sales Performance Tracking Flow', 1, 14, true),
--     ('A/B Test Implementation Flow', 1, 15, true),
--     ('Web Traffic Analysis Flow', 1, 16, true),
--     ('Employee Training and Growth Flow', 1, 17, true),
--     ('Supplier Relationship Enhancement Flow', 1, 18, true),
--     ('Product Development Strategy Flow', 1, 19, true),
--     ('User Insight Discovery Flow', 1, 20, true),
--     ('Prototype Testing and Refinement Flow', 1, 21, true),
--     ('Data-driven Decision Support Flow', 1, 22, true),
--     ('Stakeholder Engagement and Management Flow', 1, 23, true),
--     ('Risk Mitigation and Prevention Flow', 1, 24, true),
--     ('Visual Content Production Optimization Flow', 1, 25, true),
--     ('Customer Satisfaction Evaluation Flow', 1, 26, true),
--     ('Go-to-Market Plan Development Flow', 1, 27, true),
--     ('Customer Behavior Monitoring Flow', 1, 28, true),
--     ('User Onboarding Enhancement Flow', 1, 29, true),
--     ('Usability Testing and Evaluation Flow', 1, 30, true);
--
--
-- INSERT INTO Flow (name, flow_type, subtheme_id, is_active)
-- VALUES
--     ('Customer Feedback Analysis Workflow', 1, 1, true),
--     ('Industry Trends Research Flow', 1, 2, true),
--     ('Social Media Interaction and Engagement Flow', 1, 3, true),
--     ('User Interface and Experience Enhancement Flow', 1, 4, true),
--     ('Email Marketing Campaign Flow', 1, 5, true),
--     ('Search Engine Optimization Strategy Flow', 1, 6, true),
--     ('Interdepartmental Collaboration and Communication Flow', 1, 7, true),
--     ('Agile Project Development Flow', 1, 8, true),
--     ('Technical Support and Issue Resolution Flow', 1, 9, true),
--     ('Usability Testing and Evaluation Process Flow', 1, 10, true),
--     ('Competitor Analysis and Intelligence Flow', 1, 11, true),
--     ('Digital Advertising Campaign Optimization Flow', 1, 12, true),
--     ('Document Management and Organization Flow', 1, 13, true),
--     ('Sales Performance Analysis and Tracking Flow', 1, 14, true),
--     ('A/B Testing Implementation and Analysis Flow', 1, 15, true),
--     ('Web Traffic Monitoring and Analysis Flow', 1, 16, true),
--     ('Employee Training and Development Program Flow', 1, 17, true),
--     ('Supplier Relationship Management and Enhancement Flow', 1, 18, true),
--     ('Product Roadmap Planning and Management Flow', 1, 19, true),
--     ('User Research and Insights Generation Flow', 1, 20, true),
--     ('Prototype Testing and Iteration Process Flow', 1, 21, true),
--     ('Data-driven Decision Making and Support Flow', 1, 22, true),
--     ('Stakeholder Relationship Management and Engagement Flow', 1, 23, true),
--     ('Risk Identification and Management Flow', 1, 24, true),
--     ('Visual Content Creation and Optimization Flow', 1, 25, true),
--     ('Customer Satisfaction Monitoring and Analysis Flow', 1, 26, true),
--     ('Go-to-Market Strategy Development and Implementation Flow', 1, 27, true),
--     ('Customer Behavior Analysis and Insights Flow', 1, 28, true),
--     ('User Onboarding Process Enhancement Flow', 1, 29, true),
--     ('Usability Studies and Heuristic Evaluation Process Flow', 1, 30, true);



-- Now insert Yes/No questions
INSERT INTO yes_no_question (id, flow_flow_id, question_content)
VALUES (1, 1, 'Is climate change primarily caused by human activities?'),
       (2, 1, 'Do you agree that electric vehicles are a good alternative to fuel-based cars?');
--        (3, 1, 'Should governments invest more in renewable energy resources?'),
--        (4, 1, 'Is it important to implement stricter data privacy laws?'),
--        (5, 1, 'Can online education effectively replace traditional classroom learning?'),
--        (6, 1, 'Should plastic straws be banned to reduce pollution?'),
--        (7, 1, 'Do you think remote work improves employee productivity?'),
--        (8, 1, 'Is it necessary for all employees to receive cybersecurity training?'),
--        (9, 1, 'Should healthcare be free for everyone?'),
--        (10, 1, 'Is it ethical to use AI in hiring processes?'),
--        (11, 2, 'Do you believe in the importance of diversity and inclusion in the workplace?'),
--        (12, 2, 'Should companies prioritize sustainability in their business practices?'),
--        (13, 2, 'Is it essential for organizations to promote work-life balance for their employees?'),
--        (14, 2, 'Should companies offer flexible work arrangements, such as telecommuting or flextime?'),
--        (15, 2, 'Is it important for businesses to have a strong online presence in today''s digital age?'),
--        (16, 2, 'Do you support the implementation of a minimum wage increase?'),
--        (17, 2, 'Should companies provide comprehensive training programs for employee skill development?'),
--        (18, 2, 'Is it beneficial for companies to prioritize employee health and wellness programs?'),
--        (19, 2, 'Should organizations adopt more environmentally friendly practices to reduce their carbon footprint?'),
--        (20, 2, 'Do you think companies should be transparent about their diversity and inclusion efforts?'),
--        (21, 3, 'Do you believe that education is the key to reducing poverty?'),
--        (22, 3, 'Should governments provide financial assistance to small businesses during economic downturns?'),
--        (23, 3, 'Is it important for communities to invest in infrastructure development?'),
--        (24, 3, 'Should the government prioritize funding for scientific research and innovation?'),
--        (25, 3, 'Do you support initiatives to promote gender equality and women''s rights?'),
--        (26, 3, 'Should the government provide subsidies for renewable energy adoption?'),
--        (27, 3, 'Is it important to invest in programs that address mental health issues in society?'),
--        (28, 3, 'Should governments implement policies to address income inequality?'),
--        (29, 3, 'Do you believe in the importance of preserving natural habitats and biodiversity?'),
--        (30, 3, 'Should the government provide free access to essential services such as healthcare and education?');




-- Insert questions into the 'multiple_choice_question' table
INSERT INTO multiple_choice_question (id, flow_flow_id, question_content)
VALUES (1, 1, 'What is the largest planet in our solar system?'),
       (2, 1, 'What does DNA stand for?');
--        (3, 1, 'Who wrote "Macbeth"?'),
--        (4, 1, 'What year did the Titanic sink?'),
--        (5, 1, 'What is the hardest natural substance on Earth?'),
--        (6, 1, 'How many hearts does an octopus have?'),
--        (7, 1, 'What is the capital of Australia?'),
--        (8, 1, 'Who painted the Mona Lisa?'),
--        (9, 1, 'What temperature does water boil at?'),
--        (10, 1, 'What is the longest river in the world?'),
--        (11, 1, 'What is the chemical symbol for gold?'),
--        (12, 1, 'Who discovered penicillin?'),
--        (13, 1, 'What is the main component of air?'),
--        (14, 1, 'Which planet is known as the Red Planet?'),
--        (15, 1, 'What is the capital of France?'),
--        (16, 1, 'Who wrote "To Kill a Mockingbird"?'),
--        (17, 1, 'What is the square root of 144?'),
--        (18, 1, 'What is the capital of Japan?'),
--        (19, 1, 'What is the chemical symbol for water?'),
--        (20, 1, 'Who was the first person to step on the moon?'),
--        (21, 1, 'What is the largest ocean on Earth?'),
--        (22, 1, 'What is the study of living organisms called?'),
--        (23, 1, 'What is the capital of Brazil?'),
--        (24, 1, 'Who wrote "Romeo and Juliet"?'),
--        (25, 1, 'What is the freezing point of water?'),
--        (26, 1, 'What is the currency of Germany?'),
--        (27, 1, 'What is the chemical symbol for oxygen?'),
--        (28, 1, 'Who is the current president of the United States?'),
--        (29, 1, 'What is the capital of Canada?'),
--        (30, 1, 'Who painted "The Starry Night"?');



INSERT INTO open_question (id, flow_flow_id, question_content)
VALUES (1, 1, 'How does globalization affect local economies?'),
       (2, 1, 'What are the social implications of artificial intelligence?');
--        (3, 1, 'How can we promote sustainable agriculture practices?'),
--        (4, 1, 'What is the future of renewable energy technology?'),
--        (5, 1, 'What impact does social media have on mental health?'),
--        (6, 1, 'How can we address the digital divide in education?'),
--        (7, 1, 'What role does culture play in shaping individual identity?'),
--        (8, 1, 'How can businesses foster diversity and inclusion in the workplace?'),
--        (9, 1, 'What are the ethical considerations of genetic engineering?'),
--        (10, 1, 'How do socioeconomic factors influence access to healthcare?'),
--        (11, 1, 'What challenges do refugees face in integrating into new societies?'),
--        (12, 1, 'How does globalization impact cultural diversity?'),
--        (13, 1, 'What strategies can combat systemic racism in society?'),
--        (14, 1, 'How can we achieve gender equality in the workplace?'),
--        (15, 1, 'What are the environmental consequences of deforestation?'),
--        (16, 1, 'How can technology be used to improve disaster response efforts?'),
--        (17, 1, 'What role should governments play in regulating artificial intelligence?'),
--        (18, 1, 'How does urbanization affect public health?'),
--        (19, 1, 'What are the economic implications of climate change?'),
--        (20, 1, 'How can we promote mental health awareness in schools?'),
--        (21, 1, 'What are the challenges of achieving sustainable development?'),
--        (22, 1, 'How does access to clean water impact communities?'),
--        (23, 1, 'What are the cultural impacts of globalization?'),
--        (24, 1, 'How does socioeconomic status affect educational opportunities?'),
--        (25, 1, 'What role does technology play in combating climate change?'),
--        (26, 1, 'How can we reduce food waste in our communities?'),
--        (27, 1, 'What are the ethical considerations of genetic testing?'),
--        (28, 1, 'How does social media influence political discourse?'),
--        (29, 1, 'What are the effects of automation on employment?'),
--        (30, 1, 'How can we promote peace and conflict resolution globally?'),
--        (31, 1, 'What impact does advertising have on consumer behavior?'),
--        (32, 1, 'How can we improve access to affordable housing?'),
--        (33, 1, 'What role should the arts play in education?'),
--        (34, 1, 'How do transportation systems impact urban development?'),
--        (35, 1, 'What are the challenges of healthcare delivery in rural areas?'),
--        (36, 1, 'How does globalization affect cultural identities?'),
--        (37, 1, 'What measures can be taken to reduce income inequality?'),
--        (38, 1, 'How can we promote STEM education for underrepresented groups?'),
--        (39, 1, 'What are the ethical implications of artificial intelligence in warfare?'),
--        (40, 1, 'How does globalization affect indigenous communities?'),
--        (41, 1, 'How can we address the mental health stigma in society?'),
--        (42, 1, 'What role should the government play in regulating the internet?'),
--        (43, 1, 'How does income inequality affect economic growth?'),
--        (44, 1, 'What are the challenges of sustainable waste management?'),
--        (45, 1, 'How can we improve access to quality education for all?'),
--        (46, 1, 'What impact does technology have on human relationships?'),
--        (47, 1, 'How can we promote sustainable tourism practices?'),
--        (48, 1, 'What are the barriers to healthcare access for marginalized communities?'),
--        (49, 1, 'How does globalization impact labor rights?'),
--        (50, 1, 'What strategies can be implemented to promote renewable energy adoption?');




-- INSERT INTO answer (answer_value, is_skipped, selected_choice, answer_date_time, choice_id, question_id, dtype, text_answer)
-- VALUES
--     (8, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 3, 'text', 'Sustainable agriculture can be promoted by adopting practices like crop rotation, organic farming, and permaculture. Educational outreach and government incentives can also drive adoption.'),
--     (6, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 4, 'text', 'The future of renewable energy technology is promising, with advances in solar efficiency, battery storage, wind turbine technology, and the integration of these systems into existing grids.'),
--     (5, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 5, 'text', 'Social media can have profound impacts on mental health, including issues like anxiety and depression, particularly among youths due to cyberbullying and unrealistic life comparisons.'),
--     (10, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 6, 'text', 'Addressing the digital divide requires ensuring equal access to technology and high-speed internet, improving digital literacy, and implementing policies that support technological inclusion in education.'),
--     (7, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 7, 'text', 'Culture plays a fundamental role in shaping identity by influencing values, beliefs, and behaviors, and providing a sense of belonging and historical continuity.'),
--     (9, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 8, 'text', 'Businesses can foster diversity and inclusion by implementing policies that promote equitable treatment, supporting diverse hiring practices, and creating inclusive workplace cultures.'),
--     (8, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 9, 'text', 'Ethical considerations of genetic engineering include concerns about bioethics, potential health risks, genetic discrimination, and impacts on biodiversity.'),
--     (6, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 10, 'text', 'Socioeconomic factors influence access to healthcare through disparities in income, education, and social status, which affect affordability, access to quality care, and overall health outcomes.'),
--     (9, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 11, 'text', 'Refugees face challenges such as cultural integration, language barriers, employment difficulties, and often, discrimination and inadequate access to healthcare and education.'),
--     (7, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 12, 'text', 'Globalization impacts cultural diversity by promoting intercultural exchange and hybridization, but it can also lead to the erosion of traditional cultures and languages.'),
--     (8, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 13, 'text', 'Combatting systemic racism requires comprehensive strategies including education reform, fair employment practices, judicial reform, and active community engagement.'),
--     (5, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 14, 'text', 'Achieving gender equality in the workplace requires enforcing equal pay, eliminating discriminatory practices, and promoting work-life balance initiatives to support all genders equally.'),
--     (6, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 15, 'text', 'The environmental consequences of deforestation include loss of biodiversity, disruptions in water cycles, soil erosion, and contribution to climate change through released carbon.'),
--     (10, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 16, 'text', 'Technology can improve disaster response efforts through enhanced communication systems, rapid information dissemination, use of drones for assessment and delivery, and improved resource management.'),
--     (7, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 17, 'text', 'Governments should regulate AI by ensuring transparency, accountability, and fairness in AI systems, protecting privacy, and managing the societal impacts, such as employment and security.'),
--     (8, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 18, 'text', 'Urbanization affects public health by increasing pollution, density-related stress, and potential for disease spread, but also by improving access to healthcare and social services when managed effectively.'),
--     (6, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 19, 'text', 'The economic implications of climate change include impacts on agriculture, increased costs from natural disasters, changes in productivity, and necessary shifts in energy and infrastructure investment.'),
--     (9, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 20, 'text', 'Promoting mental health awareness in schools can be achieved by implementing comprehensive health education programs, training staff to recognize mental health issues, and providing resources for students.'),
--     (7, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 21, 'text', 'Challenges of achieving sustainable development include balancing economic growth with environmental preservation, managing resource consumption, and ensuring social equity.'),
--     (8, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 22, 'text', 'Access to clean water impacts communities by improving health outcomes, enhancing productivity, supporting education, and reducing gender inequality by lessening the burden on women to collect water.'),
--     (6, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 23, 'text', 'The cultural impacts of globalization include the spread of languages and cultural practices, which can lead to cultural homogenization or a renewed interest in preserving unique cultural identities.'),
--     (9, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 24, 'text', 'Socioeconomic status affects educational opportunities through disparities in access to quality schooling, resources like tutoring and technology, and differences in social capital.'),
--     (8, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 25, 'text', 'Technology plays a crucial role in combating climate change through innovations in renewable energy, carbon capture technologies, and efficiency improvements in transportation and industry.'),
--     (5, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 26, 'text', 'Reducing food waste can be achieved by improving food storage and transportation, educating consumers on food management, and implementing policies that promote food redistribution to those in need.'),
--     (6, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 27, 'text', 'Ethical considerations of genetic testing include privacy concerns, the potential for genetic discrimination, and the psychological impact of knowing one\s genetic risks.'),
--     (7, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 28, 'text', 'Social media influences political discourse by shaping public opinion, amplifying political messages, and potentially spreading misinformation, which requires critical media literacy.'),
--     (9, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 29, 'text', 'The effects of automation on employment include job displacement in some sectors, creation of new job opportunities in others, and the need for retraining workers for the evolving job market.'),
--     (8, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 30, 'text', 'Promoting peace and conflict resolution globally requires diplomatic efforts, conflict prevention strategies, support for rule of law and human rights, and fostering economic and social development.'),
--     (6, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 31, 'text', 'Advertising impacts consumer behavior by influencing purchasing decisions through emotional appeal, brand loyalty, and by shaping consumer perceptions of needs and desires.'),
--     (9, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 32, 'text', 'Improving access to affordable housing can be addressed through policies that encourage the development of low-cost housing, subsidies for low-income individuals, and regulations to control rent increases.'),
--     (7, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 33, 'text', 'The arts play a critical role in education by enhancing creativity, critical thinking, and cultural awareness, and by providing students with ways to express themselves uniquely.'),
--     (8, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 34, 'text', 'Transportation systems impact urban development by determining land use patterns, influencing economic opportunities, and shaping the environmental footprint of cities.'),
--     (6, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 35, 'text', 'Challenges of healthcare delivery in rural areas include lack of medical facilities, shortage of healthcare professionals, and difficulties in accessing specialized care.'),
--     (9, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 36, 'text', 'Globalization affects cultural identities by exposing individuals to multiple cultural influences, which can lead to hybrid identities or challenges in maintaining traditional cultural practices.'),
--     (8, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 37, 'text', 'Measures to reduce income inequality include progressive taxation, increased access to quality education and healthcare, and policies aimed at boosting minimum wage levels.'),
--     (5, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 38, 'text', 'Promoting STEM education for underrepresented groups involves creating inclusive and supportive educational environments, providing scholarships, and engaging community partnerships for mentorship and resources.'),
--     (6, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 39, 'text', 'The ethical implications of artificial intelligence in warfare include issues around autonomy, accountability, and the potential for unintended consequences, raising significant moral and legal questions.'),
--     (7, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 40, 'text', 'Globalization affects indigenous communities by challenging their cultural practices, often leading to displacement and marginalization, but also by providing platforms for advocacy and cultural exchange.'),
--     (9, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 41, 'text', 'Addressing mental health stigma involves education to debunk myths, promoting open discussions about mental health, and supporting mental health initiatives in workplaces and schools.'),
--     (8, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 42, 'text', 'The government should play a role in regulating the internet to ensure privacy, prevent cybercrimes, and maintain fair access, while balancing these needs with freedom of expression.'),
--     (6, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 43, 'text', 'Income inequality affects economic growth by limiting the overall consumer spending necessary for growth and by reducing social mobility, potentially leading to economic instability.'),
--     (9, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 44, 'text', 'Challenges of sustainable waste management include the need for better recycling processes, reducing production of non-recyclable materials, and encouraging consumer behavior towards sustainability.'),
--     (8, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 45, 'text', 'Improving access to quality education for all requires equitable funding for schools, targeted support for disadvantaged students, and curriculum that prepares students for a diverse and changing world.'),
--     (5, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 46, 'text', 'Technology impacts human relationships by facilitating communication and connection across distances, but also by potentially decreasing face-to-face interactions and deepening feelings of isolation.'),
--     (6, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 47, 'text', 'Promoting sustainable tourism practices involves responsible planning and management to minimize environmental impact, respect local cultures, and provide economic benefits to local communities.'),
--     (7, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 48, 'text', 'Barriers to healthcare access for marginalized communities include systemic discrimination, socioeconomic disparities, lack of culturally competent care, and geographic barriers.'),
--     (9, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 49, 'text', 'Globalization impacts labor rights by creating a race to the bottom in labor standards due to competition, but also by spreading awareness of and advocacy for better labor practices globally.'),
--     (8, FALSE, TRUE, CURRENT_TIMESTAMP, NULL, 50, 'text', 'Strategies to promote renewable energy adoption include government incentives, support for research and development, public awareness campaigns, and creating market conditions favorable to renewable technologies.');




INSERT INTO installation_flows (installation_id, flows_id)
VALUES
    -- Installation 1
    (1, 1); -- Flow 1
--     (1, 2), -- Flow 2
--     (1, 3), -- Flow 3
--     (1, 4), -- Flow 4
--     (1, 5), -- Flow 5
--     (1, 6), -- Flow 6
--     (2, 1), -- Flow 1
--     (2, 3), -- Flow 3
--     (2, 5), -- Flow 5
--     (3, 2), -- Flow 2
--     (3, 4), -- Flow 4
--     (3, 6), -- Flow 6
--     (4, 1), -- Flow 1
--     (4, 2), -- Flow 2
--     (4, 3), -- Flow 3
--     (4, 4), -- Flow 4
--     (4, 5), -- Flow 5
--     (4, 6), -- Flow 6
--     (5, 1), -- Flow 1
--     (5, 3), -- Flow 3
--     (5, 5), -- Flow 5
--     (6, 2), -- Flow 2
--     (6, 4), -- Flow 4
--     (6, 6), -- Flow 6
--     (7, 1), -- Flow 1
--     (7, 2), -- Flow 2
--     (7, 3), -- Flow 3
--     (7, 4), -- Flow 4
--     (7, 5), -- Flow 5
--     (7, 6);



-- -- DELETE FROM yes_no_question_answers;
-- INSERT INTO yes_no_question_answers (answers_id, yes_no_question_id) VALUES
-- (1, 1), (2, 2), (3, 3), (4, 4), (5, 5), (6, 6), (7, 7), (8, 8), (9, 9), (10, 10);


-- Create and insert choices into the 'choice' table
INSERT INTO choice (id, value)
VALUES
    (1, 'Jupiter'), (2, 'Saturn'), (3, 'Mars'), (4, 'Venus'),
    (5, 'Deoxyribonucleic Acid'), (6, 'Ribonucleic Acid'), (7, 'Acid DNA'), (8, 'Basic DNA');
--     (9, 3, 'William Shakespeare'), (10, 3, 'Charles Dickens'), (11, 3, 'Virginia Woolf'), (12, 3, 'Edgar Allan Poe'),
--     (13, 4, '1912'), (14, 4, '1905'), (15, 4, '1898'), (16, 4, '1923'),
--     (17, 5, 'Diamond'), (18, 5, 'Gold'), (19, 5, 'Quartz'), (20, 5, 'Ruby'),
--     (21, 6, 'Three'), (22, 6, 'One'), (23, 6, 'Two'), (24, 6, 'Four'),
--     (25, 7, 'Canberra'), (26, 7, 'Sydney'), (27, 7, 'Melbourne'), (28, 7, 'Perth'),
--     (29, 8, 'Leonardo da Vinci'), (30, 8, 'Michelangelo'), (31, 8, 'Raphael'), (32, 8, 'Donatello'),
--     (33, 9, '100°C'), (34, 9, '90°C'), (35, 9, '110°C'), (36, 9, '120°C'),
--     (37, 10, 'Amazon River'), (38, 10, 'Nile River'), (39, 10, 'Yangtze River'), (40, 10, 'Mississippi River'),
--     (41, 11, 'Au'), (42, 11, 'Ag'), (43, 11, 'Fe'), (44, 11, 'O'),
--     (45, 12, 'Alexander Fleming'), (46, 12, 'Marie Curie'), (47, 12, 'Isaac Newton'), (48, 12, 'Albert Einstein'),
--     (49, 13, 'Nitrogen'), (50, 13, 'Oxygen'), (51, 13, 'Hydrogen'), (52, 13, 'Carbon Dioxide'),
--     (53, 14, 'Mars'), (54, 14, 'Jupiter'), (55, 14, 'Saturn'), (56, 14, 'Mercury'),
--     (57, 15, 'Paris'), (58, 15, 'Lyon'), (59, 15, 'Marseille'), (60, 15, 'Nice'),
--     (61, 16, 'Harper Lee'), (62, 16, 'J.D. Salinger'), (63, 16, 'Ernest Hemingway'), (64, 16, 'F. Scott Fitzgerald'),
--     (65, 17, '12'), (66, 17, '14'), (67, 17, '16'), (68, 17, '18'),
--     (69, 18, 'Tokyo'), (70, 18, 'Kyoto'), (71, 18, 'Osaka'), (72, 18, 'Sapporo'),
--     (73, 19, 'H2O'), (74, 19, 'CO2'), (75, 19, 'NaCl'), (76, 19, 'CH4'),
--     (77, 20, 'Neil Armstrong'), (78, 20, 'Buzz Aldrin'), (79, 20, 'Michael Collins'), (80, 20, 'Yuri Gagarin'),
--     (81, 21, 'Pacific Ocean'), (82, 21, 'Atlantic Ocean'), (83, 21, 'Indian Ocean'), (84, 21, 'Arctic Ocean'),
--     (85, 22, 'Biology'), (86, 22, 'Zoology'), (87, 22, 'Ecology'), (88, 22, 'Botany'),
--     (89, 23, 'Brasília'), (90, 23, 'Rio de Janeiro'), (91, 23, 'São Paulo'), (92, 23, 'Salvador'),
--     (93, 24, 'William Shakespeare'), (94, 24, 'Jane Austen'), (95, 24, 'Mark Twain'), (96, 24, 'Agatha Christie'),
--     (97, 25, '0°C'), (98, 25, '32°C'), (99, 25, '100°C'), (100, 25, '-10°C'),
--     (101, 26, 'Euro'), (102, 26, 'Deutsche Mark'), (103, 26, 'Franc'), (104, 26, 'Yen'),
--     (105, 27, 'O'), (106, 27, 'C'), (107, 27, 'N'), (108, 27, 'H'),
--     (109, 28, 'Joe Biden'), (110, 28, 'Donald Trump'), (111, 28, 'Barack Obama'), (112, 28, 'George W. Bush'),
--     (113, 29, 'Ottawa'), (114, 29, 'Toronto'), (115, 29, 'Vancouver'), (116, 29, 'Montreal'),
--     (117, 30, 'Vincent van Gogh'), (118, 30, 'Pablo Picasso'), (119, 30, 'Claude Monet'), (120, 30, 'Salvador Dalí');


-- Insert relationships into 'multiple_choice_question_possible_choices'
INSERT INTO multiple_choice_question_possible_choices (multiple_choice_question_id, possible_choices_id)
VALUES
    (1, 1), (1, 2), (1, 3), (1, 4),
    (2, 5), (2, 6), (2, 7), (2, 8);
--     (3, 9), (3, 10), (3, 11), (3, 12),
--     (4, 13), (4, 14), (4, 15), (4, 16),
--     (5, 17), (5, 18), (5, 19), (5, 20),
--     (6, 21), (6, 22), (6, 23), (6, 24),
--     (7, 25), (7, 26), (7, 27), (7, 28),
--     (8, 29), (8, 30), (8, 31), (8, 32),
--     (9, 33), (9, 34), (9, 35), (9, 36),
--     (10, 37), (10, 38), (10, 39), (10, 40),
--     (11, 41), (11, 42), (11, 43), (11, 44),
--     (12, 45), (12, 46), (12, 47), (12, 48),
--     (13, 49), (13, 50), (13, 51), (13, 52),
--     (14, 53), (14, 54), (14, 55), (14, 56),
--     (15, 57), (15, 58), (15, 59), (15, 60),
--     (16, 61), (16, 62), (16, 63), (16, 64),
--     (17, 65), (17, 66), (17, 67), (17, 68),
--     (18, 69), (18, 70), (18, 71), (18, 72),
--     (19, 73), (19, 74), (19, 75), (19, 76),
--     (20, 77), (20, 78), (20, 79), (20, 80),
--     (21, 81), (21, 82), (21, 83), (21, 84),
--     (22, 85), (22, 86), (22, 87), (22, 88),
--     (23, 89), (23, 90), (23, 91), (23, 92),
--     (24, 93), (24, 94), (24, 95), (24, 96),
--     (25, 97), (25, 98), (25, 99), (25, 100),
--     (26, 101), (26, 102), (26, 103), (26, 104),
--     (27, 105), (27, 106), (27, 107), (27, 108),
--     (28, 109), (28, 110), (28, 111), (28, 112),
--     (29, 113), (29, 114), (29, 115), (29, 116),
--     (30, 117), (30, 118), (30, 119), (30, 120);



-- -- Assume that multiple_choice_answer_id corresponds to the multiple_choice_question_id for simplicity
-- INSERT INTO answer_selected_choices (multiple_choice_answer_id, selected_choices_id)
-- VALUES
--     (1, 1),   -- Assuming the answer to question 1 was 'Jupiter'
--     (2, 5),   -- Assuming the answer to question 2 was 'Deoxyribonucleic Acid'
--     (3, 9),   -- Assuming the answer to question 3 was 'William Shakespeare'
--     (4, 13),  -- Assuming the answer to question 4 was '1912'
--     (5, 17),  -- Assuming the answer to question 5 was 'Diamond'
--     (6, 21),  -- Assuming the answer to question 6 was 'Three'
--     (7, 25),  -- Assuming the answer to question 7 was 'Canberra'
--     (8, 29),  -- Assuming the answer to question 8 was 'Leonardo da Vinci'
--     (9, 33),  -- Assuming the answer to question 9 was '100°C'
--     (10, 37), -- Assuming the answer to question 10 was 'Amazon River'
--     -- Add additional lines for the rest of the questions and their assumed correct answers
--     (11, 41),
--     (12, 45),
--     (13, 49),
--     (14, 53),
--     (15, 57),
--     (16, 61),
--     (17, 65),
--     (18, 69),
--     (19, 73),
--     (20, 77),
--     (21, 81),
--     (22, 85),
--     (23, 89),
--     (24, 93),
--     (25, 97),
--     (26, 101),
--     (27, 105),
--     (28, 109),
--     (29, 113),
--     (30, 117);



INSERT INTO comment (id, email, text)
VALUES
    (1, 'user1@example.com', 'This is a fantastic article! I learned a lot from it.'),
    (2, 'user2@example.com', 'I have some questions about the content. Can you elaborate more?'),
    (3, 'user3@example.com', 'I completely agree with the points made here.'),
    (4, 'user4@example.com', 'Interesting perspective! I never thought about it that way.'),
    (5, 'user5@example.com', 'This article needs some fact-checking.'),
    (6, 'user6@example.com', 'I appreciate the effort put into writing this.'),
    (7, 'user7@example.com', 'The examples provided are very helpful.'),
    (8, 'user8@example.com', 'I disagree with the conclusions drawn in this article.'),
    (9, 'user9@example.com', 'Can you recommend any further reading on this topic?'),
    (10, 'user10@example.com', 'I found a typo in the third paragraph.'),
    (11, 'user11@example.com', 'Great article! It helped me understand the topic better.'),
    (12, 'user12@example.com', 'Im not sure I agree with the authors perspective.'),
    (13, 'user13@example.com', 'This article is well-researched and informative.'),
    (14, 'user14@example.com', 'I enjoyed reading this. Looking forward to more content from you.'),
    (15, 'user15@example.com', 'I have some reservations about the arguments presented here.'),
    (16, 'user16@example.com', 'The writing style is engaging and easy to follow.'),
    (17, 'user17@example.com', 'I would love to see some real-life examples to support the points made.'),
    (18, 'user18@example.com', 'This article lacks depth in its analysis.'),
    (19, 'user19@example.com', 'Im impressed by the thoroughness of this article.'),
    (20, 'user20@example.com', 'The topic is timely and relevant.'),
    (21, 'user21@example.com', 'I found a grammatical error in the conclusion.'),
    (22, 'user22@example.com', 'Im not sure the sources cited are reliable.'),
    (23, 'user23@example.com', 'This article changed my perspective on the issue.'),
    (24, 'user24@example.com', 'I would appreciate more data to support the claims made here.'),
    (25, 'user25@example.com', 'The arguments presented are compelling.'),
    (26, 'user26@example.com', 'I disagree with some of the points made in this article.'),
    (27, 'user27@example.com', 'Im inspired to do further research on this topic.'),
    (28, 'user28@example.com', 'The author provides a fresh take on a familiar topic.'),
    (29, 'user29@example.com', 'I found this article to be biased.'),
    (30, 'user30@example.com', 'Im not convinced by the arguments presented here.'),
    (31, 'user31@example.com', 'I appreciate the authors perspective on this.'),
    (32, 'user32@example.com', 'The writing could be more concise.'),
    (33, 'user33@example.com', 'This article presents a well-rounded view of the topic.'),
    (34, 'user34@example.com', 'I would like to see more references to support the claims made here.'),
    (35, 'user35@example.com', 'This article provides valuable insights into the subject matter.'),
    (36, 'user36@example.com', 'Im intrigued by the ideas presented here.'),
    (37, 'user37@example.com', 'The formatting of this article could be improved.'),
    (38, 'user38@example.com', 'I resonate with the arguments made in this article.'),
    (39, 'user39@example.com', 'Im skeptical about the conclusions drawn in this article.'),
    (40, 'user40@example.com', 'Overall, I found this article to be informative and engaging.');


INSERT INTO scale_question (flow_flow_id, id, question_content)
VALUES
    (1, 6, 'How satisfied are you with the ease of navigation on our website?'),
    (1, 7, 'On a scale from 1 to 10, how likely are you to purchase from us again?');
--     (1, 8, 'How would you rate the speed of our delivery service?'),
--     (1, 9, 'How likely are you to engage with us on social media in the future?'),
--     (1, 10, 'Rate the helpfulness of our customer support team.'),
--     (1, 11, 'How satisfied are you with the variety of products we offer?'),
--     (1, 12, 'On a scale from 1 to 10, how clear is our pricing structure?'),
--     (1, 13, 'How would you rate the accuracy of product descriptions on our website?'),
--     (1, 14, 'How effective do you find our email marketing campaigns?'),
--     (1, 15, 'Rate the ease of use of our mobile app.'),
--     (1, 16, 'How satisfied are you with the selection of payment options available?'),
--     (1, 17, 'On a scale from 1 to 10, how likely are you to participate in our loyalty program?'),
--     (1, 18, 'How would you rate the relevance of our product recommendations?'),
--     (1, 19, 'How likely are you to refer a friend to our company?'),
--     (1, 20, 'Rate the responsiveness of our website on different devices.'),
--     (1, 21, 'How satisfied are you with the frequency of our product updates?'),
--     (1, 22, 'On a scale from 1 to 10, how well do our products meet your needs?'),
--     (1, 23, 'How would you rate the accessibility of our customer service?'),
--     (1, 24, 'How likely are you to provide feedback to us in the future?'),
--     (1, 25, 'Rate the reliability of our product information.'),
--     (1, 26, 'How satisfied are you with the level of customization we offer?'),
--     (1, 27, 'On a scale from 1 to 10, how likely are you to attend our future events?'),
--     (1, 28, 'How would you rate the clarity of our return and refund policy?'),
--     (1, 29, 'How likely are you to explore other products in our catalog?'),
--     (1, 30, 'Rate the value for money of our products.');


-- Insert data into your table (assuming the table is named 'subtheme_emails')
-- INSERT INTO contact_info (subtheme_id, email)
-- VALUES
--     (1, 'user1@example.com'),
--     (2, 'user2@example.com'),
--     (3, 'user3@example.com'),
--     (4, 'user4@example.com'),
--     (5, 'user5@example.com'),
--     (6, 'user6@example.com'),
--     (7, 'user7@example.com'),
--     (8, 'user8@example.com'),
--     (9, 'user9@example.com'),
--     (10, 'user10@example.com');


-- INSERT INTO multiple_choice_question_answers (answers_id, multiple_choice_question_id)
-- VALUES
--     (1, 1),  -- Answer ID 1 for Question ID 1
--     (2, 2),  -- Answer ID 2 for Question ID 2
--     (3, 3),  -- Answer ID 3 for Question ID 3
--     (4, 4),  -- Answer ID 4 for Question ID 4
--     (5, 5),  -- Answer ID 5 for Question ID 5
--     (6, 6),  -- Answer ID 6 for Question ID 6
--     (7, 7),  -- Answer ID 7 for Question ID 7
--     (8, 8),  -- Answer ID 8 for Question ID 8
--     (9, 9),  -- Answer ID 9 for Question ID 9
--     (10, 10); -- Answer ID 10 for Question ID 10



-- INSERT INTO open_question_answers (answers_id, open_question_id)
-- VALUES
--     (3, 3),  -- Mapping answer ID 3 to question ID 3
--     (4, 4),  -- Mapping answer ID 4 to question ID 4
--     (5, 5),  -- Mapping answer ID 5 to question ID 5
--     (6, 6),  -- Mapping answer ID 6 to question ID 6
--     (7, 7),  -- Mapping answer ID 7 to question ID 7
--     (8, 8),  -- Mapping answer ID 8 to question ID 8
--     (9, 9),  -- Mapping answer ID 9 to question ID 9
--     (10, 10),  -- Mapping answer ID 10 to question ID 10
--     (11, 11),  -- Mapping answer ID 11 to question ID 11
--     (12, 12),  -- Mapping answer ID 12 to question ID 12
--     (13, 13),  -- Mapping answer ID 13 to question ID 13
--     (14, 14),  -- Mapping answer ID 14 to question ID 14
--     (15, 15),  -- Mapping answer ID 15 to question ID 15
--     (16, 16),  -- Mapping answer ID 16 to question ID 16
--     (17, 17),  -- Mapping answer ID 17 to question ID 17
--     (18, 18),  -- Mapping answer ID 18 to question ID 18
--     (19, 19),  -- Mapping answer ID 19 to question ID 19
--     (20, 20),  -- Mapping answer ID 20 to question ID 20
--     (21, 21),  -- Mapping answer ID 21 to question ID 21
--     (22, 22),  -- Mapping answer ID 22 to question ID 22
--     (23, 23),  -- Mapping answer ID 23 to question ID 23
--     (24, 24),  -- Mapping answer ID 24 to question ID 24
--     (25, 25),  -- Mapping answer ID 25 to question ID 25
--     (26, 26),  -- Mapping answer ID 26 to question ID 26
--     (27, 27),  -- Mapping answer ID 27 to question ID 27
--     (28, 28),  -- Mapping answer ID 28 to question ID 28
--     (29, 29),  -- Mapping answer ID 29 to question ID 29
--     (30, 30);

-- INSERT INTO proposal (like_number, proposal_status, date_time,  subtheme_id, contact_info_email, description, image, video)
-- VALUES
--     (45, 'DECLINED', CURRENT_TIMESTAMP, 1, 'user1@example.com', 'Project aimed at providing clean drinking water access to remote rural communities using sustainable technologies.', NULL, NULL),
--     (120, 'PENDING', CURRENT_TIMESTAMP, 2, 'user2@example.com', 'Initiative to establish mentorship programs for underprivileged youth to enhance their career prospects.', NULL, NULL),
--     (30, 'DECLINED', CURRENT_TIMESTAMP, 3, 'user3@example.com', 'Proposal for developing an app to facilitate waste management and recycling efforts in urban areas.', NULL, NULL);


INSERT INTO proposal (contact_email, description, image_url, creation_time, subtheme_id)
VALUES
    ('contact1@example.com', 'This is the first proposal.', 'https://sportshub.cbsistatic.com/i/2023/08/30/396140fc-1692-4a2a-9a76-3d4707980773/adventure-time.jpg', NOW(), 1),
    ('contact2@example.com', 'This is the second proposal.', 'https://static1.cbrimages.com/wordpress/wp-content/uploads/2018/08/jake-the-dog-pure-css-adventure-time-wallpaper-by-sangreprimitiva-d5vs51f.jpg', NOW(), 1),
    ('contact3@example.com', 'This is the third proposal.', 'https://www.syfy.com/sites/syfy/files/2020/04/marceline-jam.jpg', NOW(), 1),
    ('contact3@example.com', 'This is the third proposal.', 'https://cdn.vox-cdn.com/thumbor/yD9wAvCqDc-QaAz7IJ9nN_Z5wPo=/0x0:1280x720/1200x0/filters:focal(0x0:1280x720):no_upscale()/cdn.vox-cdn.com/uploads/chorus_asset/file/12786965/maxresdefault.jpg', NOW(), 1);

-- INSERT INTO proposal_comments (comments_id, proposal_id)
-- VALUES
--     (1, 11),
--     (2, 12),
--     (3, 13);

INSERT INTO interaction_session (end_time, installation_id, notes_id, start_time)
VALUES (null, 3, null, '2024-01-03 16:00:00'),
       (null, 1, null, '2024-01-03 16:00:00');
