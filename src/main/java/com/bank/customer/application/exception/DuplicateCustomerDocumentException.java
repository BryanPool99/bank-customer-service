package com.bank.customer.application.exception;

public class DuplicateCustomerDocumentException extends RuntimeException {

	public DuplicateCustomerDocumentException(String documentNumber) {
		super("Customer document already registered: " + documentNumber);
	}
}
