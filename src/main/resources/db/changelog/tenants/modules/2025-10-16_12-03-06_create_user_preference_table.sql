--liquibase formatted sql

--changeset ronak:2025-10-16_12-03-06
-- 1️⃣ Create table
CREATE TABLE user_preferences (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    min_age INT,
    max_age INT,
    min_distance_km INT,
    max_distance_km INT,
    interest_match_priority BOOLEAN DEFAULT FALSE,
    preferred_venues JSONB,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    CONSTRAINT fk_user_preferences_user
        FOREIGN KEY (user_id)
        REFERENCES signup(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

-- 2️⃣ Index for faster lookup by user_id
CREATE INDEX idx_userpreferences_userid ON user_preferences(user_id);
