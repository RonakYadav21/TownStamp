--liquibase formatted sql

--changeset piyush:2025-10-13_14-20-31

CREATE TABLE IF NOT EXISTS user_profile(
    id BIGSERIAL PRIMARY KEY,
    full_name TEXT NOT NULL,
    dob DATE NOT NULL,
    about TEXT NOT NULL,
    gender VARCHAR(50) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP
);

--changeset piyush:2025-10-13_14-20-31-v1
ALTER TABLE user_profile
ADD COLUMN user_id BIGINT NOT NULL;

--changeset piyush:2025-10-13_14-20-31-v2
ALTER TABLE user_profile
ADD CONSTRAINT fk_user_profile_user
FOREIGN KEY (user_id)
REFERENCES signup(id)
ON DELETE CASCADE
ON UPDATE CASCADE;

--changeset piyush:2025-10-13_14-20-31-v3
ALTER TABLE user_profile
ADD COLUMN IF NOT EXISTS occupation VARCHAR(50);

--changeset piyush:2025-10-13_14-20-31-v4
ALTER TABLE user_profile
ADD COLUMN IF NOT EXISTS religion VARCHAR(50) NOT NULL;

--changeset piyush:2025-10-13_14-20-31-v5
ALTER TABLE user_profile
ADD COLUMN IF NOT EXISTS relationship_status VARCHAR(50);

--changeset piyush:2025-10-13_14-20-31-v6
ALTER TABLE user_profile
ADD COLUMN IF NOT EXISTS height DOUBLE PRECISION;

--changeset piyush:2025-10-13_14-20-31-v7
ALTER TABLE user_profile
ADD COLUMN IF NOT EXISTS weight DOUBLE PRECISION;

--changeset piyush:2025-10-13_14-20-31-v8
ALTER TABLE user_profile
ADD COLUMN IF NOT EXISTS profile_photo VARCHAR(500) NULL;

--changeset piyush:2025-10-13_14-20-31-v9
ALTER TABLE user_profile
ADD COLUMN IF NOT EXISTS background_photo VARCHAR(500) NULL;