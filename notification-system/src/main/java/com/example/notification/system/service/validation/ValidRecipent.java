package com.example.notification.system.service.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = RecipientValidator.class)
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidRecipient {

    String message() default "Invalid recipient format";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
