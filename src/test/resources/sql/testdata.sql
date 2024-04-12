INSERT INTO "organization" (name, description, organization_type, is_blocked)
VALUES ('Karel De Grote', 'School', 'COLLEGE', FALSE);


-- password = password
INSERT INTO "users" (first_name, last_name, username, password, is_blocked, role, organization_id, dtype)
VALUES ('Bob', 'Mob', 'orgAdmin', '$2a$12$.Ezsj7vfgmCpqA5Lq6CkBuHS0Q3qHrQY6rmu/P9m2VF0H2WerhPci', FALSE, 'ORG_ADMIN', 1, 'DISC_ORG_ADMIN');

-- insert with id 1 so i can use it in tests
INSERT INTO project (name, description, start_data, deadline, project_status, organization_id)
VALUES ('Sample Project', 'Sample project description', CURRENT_DATE, '2025-01-01', 1, 1);

INSERT INTO subtheme (name, description, project_id)
VALUES ('Subtheme Name', 'Subtheme Description', 1);

INSERT INTO flow (flow_type, subtheme_id, is_active)
VALUES ( 0, 1, true);
