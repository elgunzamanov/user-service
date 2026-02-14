# ============================== SCHEMA ==============================
CREATE DATABASE IF NOT EXISTS usersdb;

DROP TABLE IF EXISTS users_roles;
DROP TABLE IF EXISTS roles;
DROP TABLE IF EXISTS users;

USE usersdb;

CREATE TABLE IF NOT EXISTS users
(
	id                            BIGINT AUTO_INCREMENT PRIMARY KEY,
	first_name                    VARCHAR(50)  NOT NULL,
	last_name                     VARCHAR(50)  NOT NULL,
	email                         VARCHAR(150) NOT NULL,
	password_hash                 VARCHAR(255) NOT NULL,
	is_verified                   BOOLEAN      NOT NULL DEFAULT FALSE,
	is_enabled                    BOOLEAN      NOT NULL DEFAULT TRUE,
	verification_token            VARCHAR(255) NULL,
	verification_token_expires_at TIMESTAMP    NULL,
	accept_terms                  BOOLEAN      NOT NULL DEFAULT FALSE,
	accept_terms_at               TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
	created_at                    TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
	created_by                    VARCHAR(255) NOT NULL,
	updated_at                    TIMESTAMP    NULL     DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
	updated_by                    VARCHAR(255) NULL,
	deleted_at                    TIMESTAMP    NULL,
	deleted_by                    VARCHAR(255) NULL,
	CONSTRAINT uq_users_email UNIQUE (email)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4;

CREATE TABLE IF NOT EXISTS roles
(
	id         INT AUTO_INCREMENT PRIMARY KEY,
	name       VARCHAR(30)  NOT NULL,
	created_at TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
	created_by VARCHAR(255) NOT NULL,
	updated_at TIMESTAMP    NULL     DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
	updated_by VARCHAR(255) NULL,
	deleted_at TIMESTAMP    NULL,
	deleted_by VARCHAR(255) NULL,
	CONSTRAINT uq_roles_name UNIQUE (name)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4;

CREATE TABLE IF NOT EXISTS users_roles
(
	user_id BIGINT NOT NULL,
	role_id INT    NOT NULL,

	CONSTRAINT fk_users_roles_user
		FOREIGN KEY (user_id) REFERENCES users (id),
	CONSTRAINT fk_users_roles_role
		FOREIGN KEY (role_id) REFERENCES roles (id),

	PRIMARY KEY (user_id, role_id)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4;

# ============================== INITIAL DATA ==============================
INSERT INTO users (first_name, last_name, email, password_hash, is_verified, accept_terms, accept_terms_at, created_at,
						 created_by)
VALUES ('Admin', 'Admin', 'admin@example.com',
		  '{bcrypt}$2a$12$WgXVDQDiKLIvOlTm0aqkxeIvc.ov8mCAZwZvRHd42Le2vAwTBeRnK', true,
		  true, NOW(), NOW(), 'Anonymous'),
		 ('Publisher1', 'Publisher1', 'publisher1@example.com',
		  '{bcrypt}$2a$12$WgXVDQDiKLIvOlTm0aqkxeIvc.ov8mCAZwZvRHd42Le2vAwTBeRnK', true,
		  true, NOW(), NOW(), 'Anonymous'),
		 ('Publisher2', 'Publisher2', 'publisher2@example.com',
		  '{bcrypt}$2a$12$WgXVDQDiKLIvOlTm0aqkxeIvc.ov8mCAZwZvRHd42Le2vAwTBeRnK', true,
		  true, NOW(), NOW(), 'Anonymous'),
		 ('User', 'User', 'user@example.com',
		  '{bcrypt}$2a$12$WgXVDQDiKLIvOlTm0aqkxeIvc.ov8mCAZwZvRHd42Le2vAwTBeRnK', true,
		  true, NOW(), NOW(), 'Anonymous');

INSERT INTO roles (name, created_at, created_by)
VALUES ('ADMIN', NOW(), 'Anonymous'),
		 ('PUBLISHER', NOW(), 'Anonymous'),
		 ('USER', NOW(), 'Anonymous');

INSERT INTO users_roles (user_id, role_id)
VALUES (1, 1),
		 (2, 2),
		 (3, 2),
		 (4, 3);
