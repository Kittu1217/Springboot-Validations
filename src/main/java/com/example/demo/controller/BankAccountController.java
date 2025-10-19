package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.BankAccount;

import jakarta.validation.Valid;

@RestController
public class BankAccountController {

	@PostMapping("/send")
	public ResponseEntity<String> createResource(@Valid @RequestBody BankAccount bank) {
		System.out.println("Bank Object = " + bank);
	    return ResponseEntity.ok("Success");
	}
}
