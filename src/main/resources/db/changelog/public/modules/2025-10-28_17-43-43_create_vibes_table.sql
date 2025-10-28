--liquibase formatted sql

--changeset ronak:2025-10-28_17-43-43
CREATE TABLE vibes (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE
);

