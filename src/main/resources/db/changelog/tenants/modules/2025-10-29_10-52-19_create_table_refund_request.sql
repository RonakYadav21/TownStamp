--liquibase formatted sql

-- changeset Rounak:2025-10-29_10-52-19

CREATE TABLE refund_request (
    id BIGSERIAL PRIMARY KEY,
    transaction_id BIGINT NOT NULL,
    reason TEXT,
    status VARCHAR(20) DEFAULT 'PENDING',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_refund_transaction FOREIGN KEY (transaction_id)
        REFERENCES wallet_transaction(id) ON DELETE CASCADE
);
