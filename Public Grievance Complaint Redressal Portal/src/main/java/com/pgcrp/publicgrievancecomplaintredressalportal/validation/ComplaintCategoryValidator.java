package com.pgcrp.publicgrievancecomplaintredressalportal.validation;

import com.pgcrp.publicgrievancecomplaintredressalportal.constants.Constants;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ComplaintCategoryValidator
        implements ConstraintValidator<ValidComplaintCategory, String> {

    @Override
    public boolean isValid(
            String category,
            ConstraintValidatorContext context) {

        if (category == null || category.isBlank()) {
            return true;
        }

        return category.equalsIgnoreCase(Constants.CATEGORY_WATER)
                || category.equalsIgnoreCase(Constants.CATEGORY_ROADS)
                || category.equalsIgnoreCase(Constants.CATEGORY_ELECTRICITY)
                || category.equalsIgnoreCase(Constants.CATEGORY_SANITATION)
                || category.equalsIgnoreCase(Constants.CATEGORY_DRAINAGE);
    }
}