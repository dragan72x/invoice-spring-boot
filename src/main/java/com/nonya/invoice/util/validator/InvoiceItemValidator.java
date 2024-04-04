package com.nonya.invoice.util.validator;

import com.nonya.invoice.dto.InvoiceItemDTO;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class InvoiceItemValidator implements ConstraintValidator<ValidInvoiceItem, InvoiceItemDTO> {

    @Override
    public void initialize(ValidInvoiceItem constraintAnnotation) {
    }

    @Override
    public boolean isValid(InvoiceItemDTO item, ConstraintValidatorContext context) {
        if (item == null) {
            return true; // skip validation if the item is null
        }
        // Implement your validation logic here
        return item.getSum().equals((double)(item.getQuantity() * item.getRate()));
    }
}
