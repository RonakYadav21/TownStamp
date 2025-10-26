--liquibase formatted sql

-- changeset Rounak:2025-10-26_00-36-43

CREATE TABLE table_user_reservation (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    date DATE NOT NULL,
    hour_slot INT NOT NULL,
    session_id BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_table_user_reservation_user FOREIGN KEY (user_id)
        REFERENCES signup(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,

    CONSTRAINT fk_table_user_reservation_session FOREIGN KEY (session_id)
        REFERENCES table_chat_session(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,

    CONSTRAINT uq_user_date_hour UNIQUE (user_id, date, hour_slot)
);

CREATE INDEX idx_table_user_reservation_user ON table_user_reservation(user_id);
CREATE INDEX idx_table_user_reservation_session ON table_user_reservation(session_id);
