--liquibase formatted sql

-- changeset Rounak:2025-10-19_15-27-27
CREATE TABLE table_members (
                               table_id BIGINT NOT NULL,
                               user_id BIGINT NOT NULL,
                               role VARCHAR(10) DEFAULT 'MEMBER',
                               joined_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                               is_active BOOLEAN DEFAULT TRUE,
                               PRIMARY KEY (table_id, user_id),
                               CONSTRAINT fk_table_member_table FOREIGN KEY (table_id) REFERENCES table_entity(id),
                               CONSTRAINT fk_table_member_user FOREIGN KEY (user_id) REFERENCES signup(id)
);