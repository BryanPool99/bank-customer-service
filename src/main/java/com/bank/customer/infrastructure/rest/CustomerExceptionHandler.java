package com.bank.customer.infrastructure.rest;

import com.bank.customer.application.exception.CustomerNotFoundException;
import com.bank.customer.application.exception.DuplicateCustomerDocumentException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Converts application exceptions into stable HTTP responses.
 */
@RestControllerAdvice
public class CustomerExceptionHandler {

	private static final Logger log = LoggerFactory.getLogger(CustomerExceptionHandler.class);

	/**
	 * Translates a missing customer into HTTP 404.
	 *
	 * @param exception exception raised for the missing customer
	 * @return an empty HTTP 404 response
	 */
	@ExceptionHandler(CustomerNotFoundException.class)
	public ResponseEntity<Void> handleNotFound(CustomerNotFoundException exception) {
		log.warn("Customer request rejected: resource not found");
		return ResponseEntity.notFound().build();
	}

	/**
	 * Translates a duplicate document into HTTP 409.
	 *
	 * @param exception exception raised for the duplicate document
	 * @return an empty HTTP 409 response
	 */
	@ExceptionHandler(DuplicateCustomerDocumentException.class)
	public ResponseEntity<Void> handleDuplicateDocument(DuplicateCustomerDocumentException exception) {
		log.warn("Customer request rejected: duplicate document");
		return ResponseEntity.status(HttpStatus.CONFLICT).build();
	}

	/**
	 * Translates invalid customer input into HTTP 400.
	 *
	 * @param exception exception raised for invalid input
	 * @return an empty HTTP 400 response
	 */
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<Void> handleInvalidCustomer(IllegalArgumentException exception) {
		log.warn("Customer request rejected: invalid input");
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
	}

	/**
	 * Logs an unexpected failure and returns a generic HTTP 500 response.
	 *
	 * @param exception unexpected exception raised while handling the request
	 * @return an empty HTTP 500 response
	 */
	@ExceptionHandler(Exception.class)
	public ResponseEntity<Void> handleUnexpected(Exception exception) {
		log.error("Unexpected error while handling customer request", exception);
		return ResponseEntity.internalServerError().build();
	}
}
