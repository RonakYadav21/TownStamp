--liquibase formatted sql

-- changeset Rounak:2025-10-26_00-34-56

CREATE TABLE table_chat_session (
    id BIGSERIAL PRIMARY KEY,
    table_id BIGINT NOT NULL,
    creator_id BIGINT NOT NULL,
    joiner_id BIGINT NOT NULL,
    is_locked BOOLEAN DEFAULT FALSE,
    started_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    locked_at TIMESTAMP,
    status VARCHAR(20) DEFAULT 'ACTIVE',
    creator_voice_uploaded BOOLEAN DEFAULT FALSE,
    joiner_voice_uploaded BOOLEAN DEFAULT FALSE,
    creator_messages_sent INT DEFAULT 0,
    joiner_messages_sent INT DEFAULT 0,

    CONSTRAINT fk_table_chat_session_table FOREIGN KEY (table_id)
        REFERENCES table_entity(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,

    CONSTRAINT fk_table_chat_session_user_one FOREIGN KEY (creator_id)
        REFERENCES signup(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,

    CONSTRAINT fk_table_chat_session_user_two FOREIGN KEY (joiner_id)
        REFERENCES signup(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

CREATE INDEX idx_table_session ON table_chat_session(table_id);
