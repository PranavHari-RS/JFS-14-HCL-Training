
package com.hcl.booksapilab.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.Locale;

public class IsbnValidator
        implements ConstraintValidator<ValidIsbn, String> {

    @Override
    public boolean isValid(
            String isbn,
            ConstraintValidatorContext context) {

        if (isbn == null) {
            return true;
        }

        String value = isbn.replaceAll("[-\\s]", "").toUpperCase(Locale.ROOT);

        // ISBN-10 validation
        if (value.matches("\\d{9}[\\dX]")) {
            return isValidIsbn10(value);
        }

        // ISBN-13 validation
        if (value.matches("\\d{13}")) {
            return isValidIsbn13(value);
        }

        return false;
    }

    private boolean isValidIsbn10(String isbn) {

        int sum = 0;

        for (int i = 0; i < 10; i++) {

            int digit = (isbn.charAt(i) == 'X')
                    ? 10
                    : Character.getNumericValue(isbn.charAt(i));

            sum += digit * (10 - i);
        }

        return sum % 11 == 0;
    }

    private boolean isValidIsbn13(String isbn) {

        if (!isbn.startsWith("978") && !isbn.startsWith("979")) {
            return false;
        }

        int sum = 0;

        for (int i = 0; i < 13; i++) {

            int digit = Character.getNumericValue(isbn.charAt(i));

            sum += digit * (i % 2 == 0 ? 1 : 3);
        }

        return sum % 10 == 0;
    }
}
