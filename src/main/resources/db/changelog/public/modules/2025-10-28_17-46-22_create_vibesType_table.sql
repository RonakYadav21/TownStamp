--liquibase formatted sql

--changeset ronak:2025-10-28_17-46-22
CREATE TABLE venue_type (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    vibe_id BIGINT NOT NULL,
    CONSTRAINT fk_venue_type_vibe FOREIGN KEY (vibe_id)
        REFERENCES vibes (id)
        ON DELETE CASCADE
);
