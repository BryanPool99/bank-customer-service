package com.bank.customer.application.exception;

/**
 * Signals that a requested customer does not exist.
 */
public class CustomerNotFoundException extends RuntimeException {

	/**
	 * Creates the exception for a missing customer.
	 *
	 * @param id identifier that could not be found
	 */
	public CustomerNotFoundException(String id) {
		super("Customer not found: " + id);
	}
}
