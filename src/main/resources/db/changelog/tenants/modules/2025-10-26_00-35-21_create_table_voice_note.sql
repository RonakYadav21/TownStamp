--liquibase formatted sql

-- changeset Rounak:2025-10-26_00-35-21

CREATE TABLE table_voice_note (
    id BIGSERIAL PRIMARY KEY,
    session_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    url VARCHAR(1000),
    duration_sec INT,
    uploaded_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_table_voice_note_session FOREIGN KEY (session_id)
        REFERENCES table_chat_session(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,

    CONSTRAINT fk_table_voice_note_user FOREIGN KEY (user_id)
        REFERENCES signup(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

CREATE INDEX idx_table_voice_note_session ON table_voice_note(session_id);
CREATE INDEX idx_table_voice_note_user ON table_voice_note(user_id);
