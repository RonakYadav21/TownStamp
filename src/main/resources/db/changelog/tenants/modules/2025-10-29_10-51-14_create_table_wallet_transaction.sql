--liquibase formatted sql

-- changeset Rounak:2025-10-29_10-51-14

CREATE TABLE wallet_transaction (
    id BIGSERIAL PRIMARY KEY,
    wallet_id BIGINT NOT NULL,
    transaction_type VARCHAR(10) NOT NULL,
    amount NUMERIC(10,2) NOT NULL,
    transaction_mode VARCHAR(30),
    transaction_status VARCHAR(10) DEFAULT 'PENDING',
    reference_id VARCHAR(255),
    narration TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_wallet_transaction_wallet FOREIGN KEY (wallet_id)
        REFERENCES wallet(id) ON DELETE CASCADE
);
