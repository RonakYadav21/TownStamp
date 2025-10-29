--liquibase formatted sql

--changeset ronak:2025-10-29_17-41-19

CREATE TABLE follow (
    id BIGSERIAL PRIMARY KEY,
    follower_id BIGINT NOT NULL,
    following_id BIGINT NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT NOW(),
    
    CONSTRAINT fk_follow_follower FOREIGN KEY (follower_id)
        REFERENCES signup (id) ON DELETE CASCADE,

    CONSTRAINT fk_follow_following FOREIGN KEY (following_id)
        REFERENCES signup (id) ON DELETE CASCADE,

    CONSTRAINT uc_follower_following UNIQUE (follower_id, following_id)
);