--liquibase formatted sql

--changeset ronak:2025-10-14_12-48-43

CREATE TABLE otp_verification (
    mobile_number VARCHAR(15) NOT NULL PRIMARY KEY,
    otp VARCHAR(10) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT now()
);