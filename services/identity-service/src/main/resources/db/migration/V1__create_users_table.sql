CREATE TABLE users (
    ID                  UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    EMAIL               VARCHAR(255) NOT NULL UNIQUE,
    PASSWORD_HASH       VARCHAR(255) NOT NULL,
    ROLE                VARCHAR(255),
    CREATED_AT          TIMESTAMP NOT NULL DEFAULT now()
);