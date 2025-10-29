--liquibase formatted sql

-- changeset piyush:2025-10-29_16-41-56

CREATE TABLE user_ratings (
    id BIGSERIAL PRIMARY KEY,
    rater_id BIGINT NOT NULL,
    rated_user_id BIGINT NOT NULL,
    rating INT DEFAULT 5 NOT NULL CHECK (rating BETWEEN 1 AND 5),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_user_ratings_rater FOREIGN KEY (rater_id)
        REFERENCES signup(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,

    CONSTRAINT fk_user_ratings_rated_user FOREIGN KEY (rated_user_id)
        REFERENCES signup(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,

    CONSTRAINT unique_rater_rated UNIQUE (rater_id, rated_user_id)
);

-- indexes
CREATE INDEX idx_user_ratings_rater_id ON user_ratings(rater_id);
CREATE INDEX idx_user_ratings_rated_user_id ON user_ratings(rated_user_id);
CREATE INDEX idx_user_ratings_rating ON user_ratings(rating);