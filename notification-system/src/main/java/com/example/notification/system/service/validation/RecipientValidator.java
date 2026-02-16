package com.example.notification.system.service.validation;

import com.example.notification.system.service.dto.NotificationRequest;
import com.example.notification.system.service.entity.NotificationType;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.regex.Pattern;

public class RecipientValidator implements ConstraintValidator<ValidRecipient, NotificationRequest> {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    private static final Pattern PHONE_PATTERN =
            Pattern.compile("^[6-9]\\d{9}$"); // Indian 10-digit mobile

    @Override
    public boolean isValid(NotificationRequest request,
                           ConstraintValidatorContext context) {

        if (request.getType() == null || request.getRecipient() == null) {
            return true; // let other validators handle null
        }

        boolean valid;

        if (request.getType() == NotificationType.EMAIL) {

            valid = EMAIL_PATTERN.matcher(request.getRecipient()).matches();

            if (!valid) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate("Invalid email format")
                        .addPropertyNode("recipient")
                        .addConstraintViolation();
            }

            return valid;
        }

        if (request.getType() == NotificationType.SMS) {

            valid = PHONE_PATTERN.matcher(request.getRecipient()).matches();

            if (!valid) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate("Invalid phone number format")
                        .addPropertyNode("recipient")
                        .addConstraintViolation();
            }

            return valid;
        }

        return false;
    }
}
