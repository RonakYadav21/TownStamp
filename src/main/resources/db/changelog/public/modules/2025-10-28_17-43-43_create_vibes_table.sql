--liquibase formatted sql

--changeset ronak:2025-10-28_17-43-43
CREATE TABLE vibes (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE
);
--changeset ronak:2025-10-28_17-43-43-v1
ALTER TABLE vibes
ADD COLUMN image_url VARCHAR(500);