--liquibase formatted sql

-- changeset piyush:2025-10-28_17-38-50

CREATE TABLE trusted_people (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    name VARCHAR(255) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    email VARCHAR(255),
    relation VARCHAR(50) NOT NULL,

    CONSTRAINT fk_trusted_people_user FOREIGN KEY (user_id)
        REFERENCES signup(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

-- indexes
CREATE INDEX idx_trusted_people_user_id ON trusted_people(user_id);
CREATE INDEX idx_trusted_people_relation ON trusted_people(relation);

-- changeset piyush:2025-10-28_17-38-50-v1
ALTER TABLE trusted_people
ADD COLUMN IF NOT EXISTS gender VARCHAR(50);