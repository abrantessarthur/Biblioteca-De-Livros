CREATE TABLE IF NOT EXISTS pessoas (
                                       id BIGINT NOT NULL AUTO_INCREMENT,
                                       login VARCHAR(255) NOT NULL UNIQUE,
    senha VARCHAR(255) NOT NULL,
    PRIMARY KEY (id)
    );