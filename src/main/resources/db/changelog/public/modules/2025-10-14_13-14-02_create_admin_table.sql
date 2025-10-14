--liquibase formatted sql

--changeset ronak:2025-10-14_13-14-02

CREATE TYPE admin_role AS ENUM ('SUPER_ADMIN', 'ADMIN');

-- changeset Ronak:2
-- Create ENUM type for status
CREATE TYPE admin_status AS ENUM ('ACCEPTED', 'REJECTED', 'PENDING');

-- changeset Ronak:3
-- Create admin table
CREATE TABLE admin (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    phone_no VARCHAR(15) NOT NULL UNIQUE,
    role admin_role NOT NULL DEFAULT 'ADMIN',
    status admin_status NOT NULL DEFAULT 'ACCEPTED',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

--changeset ronak:2025-10-14_13-14-02-v1
ALTER TABLE admin
    ALTER COLUMN role TYPE VARCHAR(20) USING role::text,
    ALTER COLUMN role SET DEFAULT 'ADMIN';

ALTER TABLE admin
    ALTER COLUMN status TYPE VARCHAR(20) USING status::text,
    ALTER COLUMN status SET DEFAULT 'ACCEPTED';