
-- Step 1: Copy existing author names into authors table
INSERT INTO authors (name)
SELECT DISTINCT b.author
FROM books b
WHERE NOT EXISTS (
    SELECT 1
    FROM authors a
    WHERE a.name = b.author
);

-- Step 2: Add author_id to books
ALTER TABLE books
    ADD COLUMN author_id BIGINT NULL;

-- Step 3: Connect existing books with their authors
UPDATE books b
    JOIN authors a ON a.name = b.author
    SET b.author_id = a.id;

-- Step 4: Make author_id mandatory
ALTER TABLE books
    MODIFY COLUMN author_id BIGINT NOT NULL;

-- Step 5: Add foreign key
ALTER TABLE books
    ADD CONSTRAINT fk_books_author
        FOREIGN KEY (author_id) REFERENCES authors(id);

-- Step 6: Remove old author text column
ALTER TABLE books
DROP COLUMN author;

-- Step 7: Add borrowing availability
ALTER TABLE books
    ADD COLUMN available BOOLEAN NOT NULL DEFAULT TRUE;

-- Step 8: Add optimistic locking version
ALTER TABLE books
    ADD COLUMN version BIGINT NOT NULL DEFAULT 0;
