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
VALUES ('Sample Project 1', 'Sample project description 1', '2024-01-01', '2025-01-01', 'ONGOING', 1),
       ('Sample Project 2', 'Sample project description 2', '2024-01-01', '2025-01-01', 'ONGOING', 1);

INSERT INTO "installation" (organization_id, city, country, location)
VALUES (1, 'Antwerp', 'Belgium', 'SCHOOL');

INSERT INTO subtheme (name, description, project_id)
VALUES ('Subtheme Name 1', 'Subtheme Description 1', 1),
       ('Subtheme Name 2', 'Subtheme Description 2', 2);

INSERT INTO proposal(contact_email, description, creation_time, subtheme_id)
VALUES ('omar@email.com', 'improvement 1', '2024-05-10 12:00 PM', 1),
       ('hamed@email.com', 'improvement 1', '2024-05-10 01:00 PM', 1),
       ('leo@email.com', 'improvement 1', '2024-05-10 02:00 PM', 1);

INSERT INTO comment(proposal_id, email, text)
VALUES (2, 'sam@email.com', 'I agree with this idea'),
       (2, 'josie@email.com', 'I disagree with this idea'),
       (2, 'margarita@email.com', 'fantastic Idea!!!');
