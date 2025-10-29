--liquibase formatted sql

-- changeset Rounak:2025-10-29_10-51-55

CREATE TABLE payment_order (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    order_id VARCHAR(255) UNIQUE NOT NULL,
    amount NUMERIC(10,2) NOT NULL,
    status VARCHAR(10) DEFAULT 'CREATED',
    payment_method VARCHAR(20) DEFAULT 'RAZORPAY',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_payment_order_user FOREIGN KEY (user_id) REFERENCES signup(id) ON DELETE CASCADE
);
