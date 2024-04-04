package com.nonya.invoice.util.validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = InvoiceItemValidator.class)
public @interface ValidInvoiceItem {
    String message() default "Invalid Invoice Item";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
