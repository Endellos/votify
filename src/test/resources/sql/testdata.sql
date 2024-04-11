INSERT INTO "organization" (name, description, organization_type, is_blocked)
VALUES ('Karel De Grote', 'School', 'COLLEGE', FALSE);


-- password = password
INSERT INTO "users" (first_name, last_name, username, password, is_blocked, role, organization_id, dtype)
VALUES ('Bob', 'Mob', 'orgAdmin', '$2a$12$.Ezsj7vfgmCpqA5Lq6CkBuHS0Q3qHrQY6rmu/P9m2VF0H2WerhPci', FALSE, 'ORG_ADMIN', 1, 'DISC_ORG_ADMIN');


