INSERT INTO "organization" (name, description, organization_type)
VALUES ('Example Organization', 'Description of the organization', 'RND');


-- password = password
INSERT INTO "users" (id, first_name, last_name, username, password, is_blocked, role, organization_id, dtype)
VALUES (2, 'Bob', 'Mob', 'orgAdmin', '$2a$12$.Ezsj7vfgmCpqA5Lq6CkBuHS0Q3qHrQY6rmu/P9m2VF0H2WerhPci',
        FALSE, 1, 1, 'OrganisationAdministrator');
