package com.example.demo.validators;

import org.springframework.stereotype.Component;

import com.example.demo.annotations.ValidateAmount;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

@Component
public class AmountValidator implements ConstraintValidator<ValidateAmount, Double>{

	@Override
	public boolean isValid(Double value, ConstraintValidatorContext context) {
        
		if (value == null) {
            return true;
        }
        if (value < 0) {
            return false;
        }
        String text = String.valueOf(value);
        int index = text.indexOf('.');
        if (index == -1) {
            return true; // No decimal part, valid
        }
        String decimalPart = text.substring(index + 1);
        return decimalPart.length() <= 2;
	}

}
