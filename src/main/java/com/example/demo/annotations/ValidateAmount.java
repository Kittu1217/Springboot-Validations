package com.example.demo.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import com.example.demo.validators.AmountValidator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = AmountValidator.class)
public @interface ValidateAmount {

	String message() default "Invalid amount, amount must be positive integers and decimal value should not excced more than 2 digits";
	Class<?>[] groups() default{};
	Class<? extends Payload>[] payload() default{};
}
