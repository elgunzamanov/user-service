CREATE TABLE IF NOT EXISTS users
(
	id            BIGINT AUTO_INCREMENT PRIMARY KEY,
	email         VARCHAR(150) NOT NULL,
	password_hash VARCHAR(255) NOT NULL,
	created_at    TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
	updated_at    TIMESTAMP    NOT NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
	deleted_at    TIMESTAMP    NOT NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
	CONSTRAINT uq_users_email UNIQUE (email)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4;

CREATE TABLE IF NOT EXISTS roles
(
	id         BIGINT AUTO_INCREMENT PRIMARY KEY,
	name       VARCHAR(50) NOT NULL,
	created_at TIMESTAMP   NOT NULL DEFAULT CURRENT_TIMESTAMP,
	updated_at TIMESTAMP   NOT NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
	deleted_at TIMESTAMP   NOT NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
	CONSTRAINT uq_roles_name UNIQUE (name)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4;

CREATE TABLE IF NOT EXISTS users_roles
(
	user_id BIGINT NOT NULL,
	role_id BIGINT NOT NULL,
	PRIMARY KEY (user_id, role_id),
	CONSTRAINT fk_users_roles_user
		FOREIGN KEY (user_id) REFERENCES users (id)
			ON DELETE CASCADE,
	CONSTRAINT fk_users_roles_role
		FOREIGN KEY (role_id) REFERENCES roles (id)
			ON DELETE CASCADE
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4;

USE usersdb;

INSERT INTO users (id, email, password_hash, created_at, updated_at)
VALUES (1, 'admin@example.com', '$2a$12$6PeTeBFXe9.9DfdPkibfpezXFUZlu2MRalB9wmeTrYB46BRIsYJE6', NOW(), NOW()),
		 (2, 'publisher@example.com', '$2a$12$.OZHG.DGZtWCmaT0q/C3qebLDLD9kXup9mXr59pESg/YQLv1nDOh6', NOW(), NOW());

INSERT INTO roles (id, name, created_at)
VALUES (1, 'ADMIN', NOW()),
		 (2, 'PUBLISHER', NOW()),
		 (3, 'USER', NOW());

INSERT INTO users_roles (user_id, role_id)
VALUES (1, 1),
		 (2, 2);

