package com.hcl.booksapilab.validation;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class IsbnValidatorTest {

    private final IsbnValidator validator = new IsbnValidator();

    @Test
    void acceptsValidIsbn10AndIsbn13WithSeparators() {
        assertTrue(validator.isValid("0-8044-2957-x", null));
        assertTrue(validator.isValid("978 0 13 235088 4", null));
    }

    @Test
    void rejectsInvalidChecksumAndNonIsbn13Prefix() {
        assertFalse(validator.isValid("9780132350885", null));
        assertFalse(validator.isValid("1234567890128", null));
    }
}
