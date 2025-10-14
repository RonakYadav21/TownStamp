--liquibase formatted sql

--changeset Ronak:2025-10-13_14-31-04

CREATE TABLE user_photos (
    id BIGSERIAL PRIMARY KEY,
    image_url VARCHAR(255),
    user_id BIGINT NOT NULL,
    CONSTRAINT fk_user_photos_user
        FOREIGN KEY (user_id)
        REFERENCES signup(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);