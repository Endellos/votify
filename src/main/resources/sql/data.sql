INSERT INTO "organization" (name, description, organization_type)
VALUES ('Karel De Grote', 'School', 'COLLEGE');



ALTER TABLE users DROP CONSTRAINT users_role_check;

-- passwords are all = test
INSERT INTO "users" (id, first_name, last_name, username,
                     password, is_blocked, role, organization_id, dtype)
VALUES (1, 'hamed', 'mahdavi', 'hamedAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa',FALSE, 'ORG_ADMIN', 1, 'DISC_ORG_ADMIN');
