
-- Disable all triggers to avoid issues with foreign key constraints
DO $$ DECLARE
r RECORD;
BEGIN
FOR r IN (SELECT tablename FROM pg_tables WHERE schemaname = 'public') LOOP
    EXECUTE 'ALTER TABLE ' || quote_ident(r.tablename) || ' DISABLE TRIGGER ALL';
END LOOP;
END $$;

-- Truncate all relevant tables
TRUNCATE TABLE organization CASCADE;
TRUNCATE TABLE installation CASCADE;
TRUNCATE TABLE users CASCADE;
TRUNCATE TABLE project CASCADE;
TRUNCATE TABLE subtheme CASCADE;
TRUNCATE TABLE statement CASCADE;
TRUNCATE TABLE flow CASCADE;
TRUNCATE TABLE yes_no_question CASCADE;
TRUNCATE TABLE open_question CASCADE;
TRUNCATE TABLE scale_question CASCADE;
TRUNCATE TABLE scale_options CASCADE;
TRUNCATE TABLE single_choice_question CASCADE;
TRUNCATE TABLE choice CASCADE;
TRUNCATE TABLE single_choice_question_possible_choices CASCADE;
TRUNCATE TABLE multiple_choice_question CASCADE;
TRUNCATE TABLE multiple_choice_question_possible_choices CASCADE;

-- Re-enable all triggers
DO $$ DECLARE
r RECORD;
BEGIN
FOR r IN (SELECT tablename FROM pg_tables WHERE schemaname = 'public') LOOP
    EXECUTE 'ALTER TABLE ' || quote_ident(r.tablename) || ' ENABLE TRIGGER ALL';
END LOOP;
END $$;
