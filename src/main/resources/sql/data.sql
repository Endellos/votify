INSERT INTO "organization" (name, description, organization_type, block_expiration_time, is_blocked)
VALUES ('Example Organization', 'Description of the organization', 1, '2024/03/31 07:00 AM', TRUE);


-- password = password
INSERT INTO "users" (id, first_name, last_name, dob, username, password, is_blocked, role, organization_id, dtype)
VALUES (2, 'Bob', 'Mob', '1990-01-01T00:00:00', 'orgAdmin',
        '$2a$12$.Ezsj7vfgmCpqA5Lq6CkBuHS0Q3qHrQY6rmu/P9m2VF0H2WerhPci', TRUE, 1, 1, 'OrganisationAdministrator');
