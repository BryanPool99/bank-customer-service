package com.bank.customer.infrastructure.rest;

import com.bank.customer.application.exception.CustomerNotFoundException;
import com.bank.customer.application.exception.DuplicateCustomerDocumentException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class CustomerExceptionHandler {

	private static final Logger log = LoggerFactory.getLogger(CustomerExceptionHandler.class);

	@ExceptionHandler(CustomerNotFoundException.class)
	public ResponseEntity<Void> handleNotFound(CustomerNotFoundException exception) {
		log.warn("Customer request rejected: resource not found");
		return ResponseEntity.notFound().build();
	}

	@ExceptionHandler(DuplicateCustomerDocumentException.class)
	public ResponseEntity<Void> handleDuplicateDocument(DuplicateCustomerDocumentException exception) {
		log.warn("Customer request rejected: duplicate document");
		return ResponseEntity.status(HttpStatus.CONFLICT).build();
	}

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<Void> handleInvalidCustomer(IllegalArgumentException exception) {
		log.warn("Customer request rejected: invalid input");
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<Void> handleUnexpected(Exception exception) {
		log.error("Unexpected error while handling customer request", exception);
		return ResponseEntity.internalServerError().build();
	}
}
