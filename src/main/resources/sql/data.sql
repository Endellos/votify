INSERT INTO "organization" (name, description, organization_type)
VALUES ('Example Organization', 'Description of the organization', 1);

INSERT INTO "user" (id, first_name, last_name, dob, username, password, is_blocked, role, organization_id, dtype)
VALUES (2, 'Bob', 'Mob', '1990-01-01T00:00:00', 'admin@example.com', 'hashedPassword', FALSE, 1, 1, 'OrganisationAdministrator');
