CREATE TABLE auth_users (
    id BIGINT NOT NULL AUTO_INCREMENT,
    email VARCHAR(254) NOT NULL,
    full_name VARCHAR(120) NOT NULL,
    password_hash VARCHAR(60) NOT NULL,
    created_at TIMESTAMP(6) NOT NULL,
    CONSTRAINT pk_auth_users PRIMARY KEY (id),
    CONSTRAINT uk_auth_users_email UNIQUE (email)
) ENGINE=InnoDB;

CREATE TABLE auth_user_roles (
    user_id BIGINT NOT NULL,
    role VARCHAR(16) NOT NULL,
    CONSTRAINT pk_auth_user_roles PRIMARY KEY (user_id, role),
    CONSTRAINT fk_auth_user_roles_user FOREIGN KEY (user_id) REFERENCES auth_users (id) ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE TABLE auth_refresh_tokens (
    id BIGINT NOT NULL AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    token_hash CHAR(64) NOT NULL,
    created_at TIMESTAMP(6) NOT NULL,
    expires_at TIMESTAMP(6) NOT NULL,
    revoked_at TIMESTAMP(6) NULL,
    replaced_by_hash CHAR(64) NULL,
    CONSTRAINT pk_auth_refresh_tokens PRIMARY KEY (id),
    CONSTRAINT uk_auth_refresh_token_hash UNIQUE (token_hash),
    CONSTRAINT fk_auth_refresh_tokens_user FOREIGN KEY (user_id) REFERENCES auth_users (id) ON DELETE CASCADE,
    INDEX ix_auth_refresh_tokens_user (user_id),
    INDEX ix_auth_refresh_tokens_expiry (expires_at)
) ENGINE=InnoDB;

CREATE TABLE auth_revoked_access_tokens (
    token_id VARCHAR(36) NOT NULL,
    revoked_at TIMESTAMP(6) NOT NULL,
    expires_at TIMESTAMP(6) NOT NULL,
    CONSTRAINT pk_auth_revoked_access_tokens PRIMARY KEY (token_id),
    INDEX ix_auth_revoked_access_expiry (expires_at)
) ENGINE=InnoDB;
