--liquibase formatted sql

-- changeset Piyush:2025-10-16_13-21-22
CREATE TABLE IF NOT EXISTS interest (
    user_id BIGINT NOT NULL PRIMARY KEY,
    -- Using comma-separated values for sets (simplest way in SQL)
    adventure_travels VARCHAR(255),
    lifestyle_personalities VARCHAR(255),
    sports_fitness VARCHAR(255),
    CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES signup(id)
);

-- changeset Piyush:2025-10-16_13-21-22-v1
ALTER TABLE interest
DROP CONSTRAINT interest_pkey;

-- changeset Piyush:2025-10-16_13-21-22-v2
ALTER TABLE interest
ADD COLUMN id BIGSERIAL PRIMARY KEY;