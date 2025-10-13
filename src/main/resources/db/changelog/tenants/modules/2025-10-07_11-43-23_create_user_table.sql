--liquibase formatted sql

-- changeset Rounak:2025-10-07_11-43-23

CREATE TABLE IF NOT EXISTS users (
                      id BIGSERIAL PRIMARY KEY,
                      name TEXT NOT NULL
);
