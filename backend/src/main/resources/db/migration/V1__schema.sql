-- Schéma initial de Boussole. Une migration = un fichier, jamais modifié après fusion dans main.

CREATE TABLE formation (
    id                 BIGSERIAL PRIMARY KEY,
    parcoursup_code    VARCHAR(20)  NOT NULL UNIQUE,
    name               VARCHAR(250) NOT NULL,
    filiere            VARCHAR(20)  NOT NULL,
    establishment      VARCHAR(200) NOT NULL,
    city               VARCHAR(120) NOT NULL,
    department_code    VARCHAR(3)   NOT NULL,
    region             VARCHAR(80)  NOT NULL,
    latitude           DOUBLE PRECISION NOT NULL,
    longitude          DOUBLE PRECISION NOT NULL,
    selective          BOOLEAN      NOT NULL,
    capacity           INT          NOT NULL CHECK (capacity >= 0),
    applicants         INT          NOT NULL CHECK (applicants >= 0),
    -- pourcentages de 0 à 100 (données ouvertes Parcoursup)
    access_rate        DOUBLE PRECISION NOT NULL CHECK (access_rate BETWEEN 0 AND 100),
    pct_general        DOUBLE PRECISION NOT NULL,
    pct_techno         DOUBLE PRECISION NOT NULL,
    pct_pro            DOUBLE PRECISION NOT NULL,
    pct_mention_tb     DOUBLE PRECISION NOT NULL,
    pct_mention_b      DOUBLE PRECISION NOT NULL,
    pct_scholarship    DOUBLE PRECISION NOT NULL,
    session            INT          NOT NULL
);

CREATE TABLE student (
    id                 BIGSERIAL PRIMARY KEY,
    email              VARCHAR(254) NOT NULL UNIQUE,
    display_name       VARCHAR(80)  NOT NULL,
    bac_type           VARCHAR(20)  NOT NULL,
    expected_mention   VARCHAR(20)  NOT NULL,
    specialties        VARCHAR(200),
    city               VARCHAR(120),
    latitude           DOUBLE PRECISION,
    longitude          DOUBLE PRECISION
);

CREATE TABLE wish (
    id            BIGSERIAL PRIMARY KEY,
    student_id    BIGINT NOT NULL REFERENCES student (id) ON DELETE CASCADE,
    formation_id  BIGINT NOT NULL REFERENCES formation (id) ON DELETE CASCADE,
    position      INT    NOT NULL,
    UNIQUE (student_id, formation_id)
);

CREATE INDEX idx_formation_filiere ON formation (filiere);
CREATE INDEX idx_formation_region ON formation (region);
