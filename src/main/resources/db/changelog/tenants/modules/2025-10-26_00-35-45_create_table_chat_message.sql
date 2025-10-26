--liquibase formatted sql

-- changeset Rounak:2025-10-26_00-35-45
CREATE TABLE table_chat_message (
    id BIGSERIAL PRIMARY KEY,
    session_id BIGINT NOT NULL,
    sender_id BIGINT NOT NULL,
    type VARCHAR(20) DEFAULT 'TEXT',
    text VARCHAR(2000),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    is_system BOOLEAN DEFAULT FALSE,

    CONSTRAINT fk_table_chat_message_session FOREIGN KEY (session_id)
        REFERENCES table_chat_session(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,

    CONSTRAINT fk_table_chat_message_sender FOREIGN KEY (sender_id)
        REFERENCES signup(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

CREATE INDEX idx_table_chat_message_session ON table_chat_message(session_id);
CREATE INDEX idx_table_chat_message_sender ON table_chat_message(sender_id);
