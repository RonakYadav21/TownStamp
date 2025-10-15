--liquibase formatted sql

--changeset Ronak:2025-10-13_14-32-27


CREATE TABLE user_identity (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    aadhar_url VARCHAR(255),
    face_image_url VARCHAR(255),
    voice_recording_url VARCHAR(255),
    CONSTRAINT fk_user_identity_user
        FOREIGN KEY (user_id)
        REFERENCES signup(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);