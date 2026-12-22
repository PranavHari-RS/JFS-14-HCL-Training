
-- Create authors table
CREATE TABLE authors (
                         id BIGINT NOT NULL AUTO_INCREMENT,
                         name VARCHAR(150) NOT NULL,
                         PRIMARY KEY (id)
);

-- Create books table
CREATE TABLE books (
                       id BIGINT NOT NULL AUTO_INCREMENT,
                       title VARCHAR(255) NOT NULL,
                       author VARCHAR(255) NOT NULL,
                       price DOUBLE NOT NULL,
                       isbn VARCHAR(20) UNIQUE,
                       PRIMARY KEY (id)
);

-- Insert one sample author for testing
INSERT INTO authors (name)
VALUES ('James Gosling');
