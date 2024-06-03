INSERT INTO "organization" (name, description, organization_type, is_blocked,block_expiration_time)
VALUES ('ABC Corporation', 'Technology solutions provider', 'TECHNOLOGY', TRUE,'2024-05-26 20:37:16.000000'),
       ('Green Earth Foundation', 'Environmental conservation organization', 'NONPROFIT', FALSE,null);


INSERT INTO "users" (first_name, last_name, username, password, is_blocked, block_expiration_time, role,
                     organization_id, dtype)
VALUES ('hamed', 'mahdavi', 'hamedAdmin', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE, null,
        'ORG_ADMIN', 1, 'DISC_ORG_ADMIN');

INSERT INTO "users" (first_name, last_name, username, password, is_blocked, block_expiration_time, role,
                     dtype)
VALUES ('hamed', 'mahdavi', 'votify', '$2a$10$znGn7kb5N/S4D2bc.veqEOFA5rfbZYNCeDT5CG5MCQ0Nh9hZHaiFa', FALSE, null,
        'PLATFORM_ADMIN', 'ROLE_PLATFORM_ADMIN');



