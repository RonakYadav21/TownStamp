--liquibase formatted sql

-- changeset Rounak:2025-10-29_10-50-36

CREATE TABLE wallet (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL UNIQUE,
    current_balance NUMERIC(10,2) DEFAULT 0.00,
    currency VARCHAR(5) DEFAULT 'INR',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_wallet_user FOREIGN KEY (user_id) REFERENCES signup(id) ON DELETE CASCADE
);
