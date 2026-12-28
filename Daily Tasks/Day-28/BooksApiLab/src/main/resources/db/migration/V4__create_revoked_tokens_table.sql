CREATE TABLE revoked_tokens (
                                id BIGINT NOT NULL AUTO_INCREMENT,
                                token_id VARCHAR(100) NOT NULL,
                                expiry_date TIMESTAMP(6) NOT NULL,

                                CONSTRAINT pk_revoked_tokens PRIMARY KEY (id),
                                CONSTRAINT uk_revoked_tokens_token_id UNIQUE (token_id)
);
