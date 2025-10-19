package com.example.demo.model;

import com.example.demo.annotations.ValidateAmount;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


public class BankAccount {

	@NotNull
	private Long accNumber;
	
	@NotNull
	@NotBlank
	@Size(min = 3, max = 10)
	private String name;
	
	@NotNull
	@NotBlank
	@Email
	private String email;
	
	@NotNull
	@ValidateAmount
	private Double amount;
	
	public BankAccount() {
		super();
	}

	public Long getAccNumber() {
		return accNumber;
	}

	public void setAccNumber(Long accNumber) {
		this.accNumber = accNumber;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	@Override
	public String toString() {
		return "BankAccount [accNumber=" + accNumber + ", name=" + name + ", email=" + email + ", amount=" + amount
				+ "]";
	}
}
