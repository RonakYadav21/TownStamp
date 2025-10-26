--liquibase formatted sql

-- changeset Rounak:2025-10-26_00-36-17

CREATE TABLE table_lock_audit (
    id BIGSERIAL PRIMARY KEY,
    table_id BIGINT NOT NULL,
    session_id BIGINT NOT NULL,
    locked_by BIGINT NOT NULL,
    locked_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    reason VARCHAR(500),

    CONSTRAINT fk_table_lock_audit_table FOREIGN KEY (table_id)
        REFERENCES table_entity(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,

    CONSTRAINT fk_table_lock_audit_session FOREIGN KEY (session_id)
        REFERENCES table_chat_session(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,

    CONSTRAINT fk_table_lock_audit_locked_by FOREIGN KEY (locked_by)
        REFERENCES signup(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

CREATE INDEX idx_table_lock_audit_table ON table_lock_audit(table_id);
CREATE INDEX idx_table_lock_audit_session ON table_lock_audit(session_id);
