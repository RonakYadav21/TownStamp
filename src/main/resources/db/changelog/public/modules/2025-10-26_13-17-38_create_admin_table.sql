--liquibase formatted sql

-- =====================================================
-- 1️⃣ Create ENUM types
-- =====================================================

--changeset Ronak:2025-10-26_13-17-38-1
CREATE TYPE admin_role AS ENUM ('SUPER_ADMIN', 'ADMIN', 'MODERATOR');

--changeset Ronak:2025-10-26_13-17-38-2
CREATE TYPE admin_status AS ENUM ('PENDING', 'ACCEPTED', 'REJECTED');

-- =====================================================
-- 2️⃣ Create Admin table
-- =====================================================

--changeset Ronak:2025-10-26_13-17-38-3
CREATE TABLE admin (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    phone_no VARCHAR(15) NOT NULL UNIQUE,
    role admin_role NOT NULL DEFAULT 'ADMIN',
    status admin_status NOT NULL DEFAULT 'PENDING',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
--changeset Ronak:2025-10-26_13-17-38-4
ALTER TABLE admin
    ALTER COLUMN role TYPE VARCHAR(20) USING role::text,
    ALTER COLUMN status TYPE VARCHAR(20) USING status::text;