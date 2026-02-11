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

# USE usersdb;
#
# INSERT INTO users (first_name, last_name, email, password_hash, is_verified, accept_terms, accept_terms_at, created_at,
# 						 created_by)
# VALUES ('Admin', 'Admin', 'admin@example.com',
# 		  '{bcrypt}$2a$12$6PeTeBFXe9.9DfdPkibfpezXFUZlu2MRalB9wmeTrYB46BRIsYJE6', true,
# 		  true, NOW(), NOW(), 'Anonymous'),
# 		 ('Publisher', 'Publisher', 'publisher@example.com',
# 		  '{bcrypt}$2a$12$.OZHG.DGZtWCmaT0q/C3qebLDLD9kXup9mXr59pESg/YQLv1nDOh6', true,
# 		  true, NOW(), NOW(), 'Anonymous');
#
# INSERT INTO roles (name, created_at, created_by)
# VALUES ('ADMIN', NOW(), 'Anonymous'),
# 		 ('PUBLISHER', NOW(), 'Anonymous'),
# 		 ('USER', NOW(), 'Anonymous');
#
# INSERT INTO users_roles (user_id, role_id)
# VALUES (1, 1),
# 		 (2, 2);
#
# INSERT INTO users (first_name, last_name, email, password_hash, created_at, created_by)
# VALUES ('Elgun', 'Zamanov', 'elgunzamanv@gmail.com',
# 		  '{bcrypt}$2a$12$T63awGWnwO5rFVlYyZDAFehZfcc0bPM2s7PdL4WMPCAy44ywwC0qq', NOW(),
# 		  'Anonymous');
#
# INSERT INTO users_roles (user_id, role_id)
# VALUES (3, 3);
