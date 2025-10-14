--liquibase formatted sql

--changeset Ronak:2025-10-13_14-28-37
CREATE TABLE otp_verification (
    mobile_number VARCHAR(15) NOT NULL PRIMARY KEY,
    otp VARCHAR(10) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT now()
);

