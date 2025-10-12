--liquibase formatted sql

-- changeset Rounak:2025-10-07_14-12-25
CREATE TABLE IF NOT EXISTS public.city_registry (
                                                    id SERIAL PRIMARY KEY,
                                                    city_name VARCHAR(100) UNIQUE NOT NULL,
    schema_name VARCHAR(150) UNIQUE NOT NULL,
    created_at TIMESTAMP DEFAULT NOW()
    );

