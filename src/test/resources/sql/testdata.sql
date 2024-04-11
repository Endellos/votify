INSERT INTO "organization" (name, description, organization_type,)
VALUES ('Example Organization', 'Description of the organization', 1);


-- password = password
INSERT INTO "users" (id, first_name, last_name, dob, username, password, is_blocked, role, organization_id, dtype)
VALUES (2, 'Bob', 'Mob', '1990-01-01T00:00:00', 'orgAdmin', '$2a$12$.Ezsj7vfgmCpqA5Lq6CkBuHS0Q3qHrQY6rmu/P9m2VF0H2WerhPci', FALSE, 1, 1, 'OrganisationAdministrator');
