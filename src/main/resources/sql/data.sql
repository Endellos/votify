INSERT INTO "organization" (name, description, organization_type, is_blocked)
VALUES ('Karel De Grote', 'School', 'COLLEGE', FALSE),
       ('City Of Antwerp', 'facilities and services', 'GOVERNMENT_AGENCY', FALSE),
       ('Another Organization', 'Another Category', 'COLLEGE', FALSE),
       ('Yet Another Organization', 'Yet Another Category', 'COLLEGE', FALSE),
       ('Organization 5', 'Category 5', 'COLLEGE', FALSE),
       ('Organization 6', 'Category 6', 'COLLEGE', FALSE);


ALTER TABLE users DROP CONSTRAINT users_role_check;

-- passwords are all = test
INSERT INTO "users" (id, first_name, last_name, username,
                     password, is_blocked, role, organization_id, dtype)
VALUES (1, 'hamed', 'mahdavi', 'hamedAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa',FALSE, 'ORG_ADMIN', 1, 'DISC_ORG_ADMIN'),
       (2, 'Margarita', 'Stoyanova', 'margaritaAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa',FALSE, 'ORG_ADMIN', 2, 'DISC_ORG_ADMIN'),
       (3, 'omar', 'hammad', 'omarAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa',FALSE, 'ORG_ADMIN', 3, 'DISC_ORG_ADMIN'),
       (4, 'josiane', 'popa', 'josiAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa',FALSE, 'ORG_ADMIN', 4, 'DISC_ORG_ADMIN'),
       (5, 'Leonid', 'romaniukha', 'leoAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE, 'ORG_ADMIN', 6, 'DISC_ORG_ADMIN'),
       (6, 'artem', 'diakunchak', 'artemAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa',FALSE, 'ORG_ADMIN', 5, 'DISC_ORG_ADMIN');

INSERT INTO project (organization_id, name)
VALUES (6, 'test_project');

INSERT INTO subtheme (project_id, name)
values (1, 'test'),
       (1, 'test2'),
       (1, 'test3');

INSERT INTO flow (flow_type, subtheme_id, is_active)
VALUES (0, 1, TRUE),
       (1, 1, TRUE),
       (1, 1, TRUE),
       (1, 2, TRUE),
       (1, 3, TRUE);