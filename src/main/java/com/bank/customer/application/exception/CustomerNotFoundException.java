package com.bank.customer.application.exception;

public class CustomerNotFoundException extends RuntimeException {

	public CustomerNotFoundException(String id) {
		super("Customer not found: " + id);
	}
}
