package com.hcl.booksapilab.dto;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class BookRequestValidationTest {

    @Test
    void putRequestRequiresPrice() {
        BookRequestDto request = new BookRequestDto(
                "Clean Code", "Robert C. Martin", null, "9780132350884");

        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            Validator validator = factory.getValidator();
            assertTrue(validator.validate(request).stream()
                    .anyMatch(error -> error.getPropertyPath().toString()
                            .equals("price")));
        }
    }

    @Test
    void patchRejectsBlankSuppliedText() {
        BookPatchRequestDto request = new BookPatchRequestDto();
        request.setTitle("   ");

        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            Validator validator = factory.getValidator();
            assertTrue(validator.validate(request).stream()
                    .anyMatch(error -> error.getPropertyPath().toString()
                            .equals("title")));
        }
    }
}
