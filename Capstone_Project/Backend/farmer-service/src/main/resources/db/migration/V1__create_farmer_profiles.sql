CREATE TABLE farmer_profiles (
    id BIGINT NOT NULL AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    farm_name VARCHAR(120) NOT NULL,
    location VARCHAR(100) NOT NULL,
    address VARCHAR(300) NOT NULL,
    contact VARCHAR(32) NOT NULL,
    description VARCHAR(2000) NULL,
    created_at TIMESTAMP(6) NOT NULL,
    updated_at TIMESTAMP(6) NOT NULL,
    CONSTRAINT pk_farmer_profiles PRIMARY KEY (id),
    CONSTRAINT uk_farmer_profiles_user UNIQUE (user_id)
) ENGINE=InnoDB;
