package com.bank.customer.infrastructure.rest;

import com.bank.customer.application.exception.CustomerNotFoundException;
import com.bank.customer.application.exception.DuplicateCustomerDocumentException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class CustomerExceptionHandler {

	@ExceptionHandler(CustomerNotFoundException.class)
	public ResponseEntity<Void> handleNotFound(CustomerNotFoundException exception) {
		return ResponseEntity.notFound().build();
	}

	@ExceptionHandler(DuplicateCustomerDocumentException.class)
	public ResponseEntity<Void> handleDuplicateDocument(DuplicateCustomerDocumentException exception) {
		return ResponseEntity.status(HttpStatus.CONFLICT).build();
	}

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<Void> handleInvalidCustomer(IllegalArgumentException exception) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
	}
}
