package com.bank.customer.application.exception;

/**
 * Signals that a customer document number is already registered.
 */
public class DuplicateCustomerDocumentException extends RuntimeException {

	/**
	 * Creates the exception for a document number that is already in use.
	 *
	 * @param documentNumber duplicate document number
	 */
	public DuplicateCustomerDocumentException(String documentNumber) {
		super("Customer document already registered: " + documentNumber);
	}
}
