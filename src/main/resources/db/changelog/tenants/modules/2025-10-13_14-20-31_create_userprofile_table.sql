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