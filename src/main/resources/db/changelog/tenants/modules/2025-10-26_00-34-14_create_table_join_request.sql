--liquibase formatted sql

-- changeset Rounak:2025-10-26_00-34-14

CREATE TABLE table_join_request (
    id BIGSERIAL PRIMARY KEY,
    table_id BIGINT NOT NULL,
    requester_id BIGINT NOT NULL,
    status VARCHAR(20) DEFAULT 'PENDING', -- PENDING, ACCEPTED, REJECTED
    requested_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    response_at TIMESTAMP,
    message VARCHAR(500),
    source VARCHAR(20) DEFAULT 'MANUAL',

    CONSTRAINT fk_table_join_request_table FOREIGN KEY (table_id)
        REFERENCES table_entity(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,

    CONSTRAINT fk_table_join_request_requester FOREIGN KEY (requester_id)
        REFERENCES signup(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

-- Indexes for faster lookups
CREATE INDEX idx_table_join_request_table ON table_join_request(table_id);
CREATE INDEX idx_table_join_request_requester ON table_join_request(requester_id);
