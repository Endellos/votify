CREATE TABLE votify_dwh.dimSubtheme
(
    subthemeId SERIAL PRIMARY KEY,
    name       VARCHAR(255) NOT NULL
);

CREATE TABLE votify_dwh.dimDate
(
    dateId    SERIAL PRIMARY KEY,
    date      DATE NOT NULL,
    day       INT NOT NULL,
    month     VARCHAR(50) NOT NULL,
    hour      INT NOT NULL,
    timeOfDay VARCHAR(255) NOT NULL,
    dayOfWeek VARCHAR(255) NOT NULL
);

CREATE TABLE votify_dwh.dimLocation
(
    locationId SERIAL PRIMARY KEY,
    location   VARCHAR(255) NOT NULL,
    city       VARCHAR(255) NOT NULL,
    country    VARCHAR(255) NOT NULL
);

CREATE TABLE votify_dwh.dimSession
(
    sessionId     SERIAL PRIMARY KEY,
    age           INT NOT NULL,
    maritalStatus VARCHAR(255) NOT NULL
);

CREATE TABLE votify_dwh.factToolUsage
(
    sessionId  SERIAL,
    dateId     SERIAL,
    locationId SERIAL,
    subthemeId SERIAL,
    duration   INT NOT NULL,
    count      INT NOT NULL,
    CONSTRAINT fk_session FOREIGN KEY (sessionId) REFERENCES votify_dwh.dimSession(sessionId),
    CONSTRAINT fk_date FOREIGN KEY (dateId) REFERENCES votify_dwh.dimDate(dateId),
    CONSTRAINT fk_location FOREIGN KEY (locationId) REFERENCES votify_dwh.dimLocation(locationId),
    CONSTRAINT fk_subtheme FOREIGN KEY (subthemeId) REFERENCES votify_dwh.dimSubtheme(subthemeId)
);
