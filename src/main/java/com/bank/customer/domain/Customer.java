package com.bank.customer.domain;

import java.util.Objects;

public record Customer(
		String id,
		CustomerType customerType,
		DocumentType documentType,
		String documentNumber,
		String firstName,
		String lastName,
		String businessName,
		String email,
		String phone) {

	public Customer {
		Objects.requireNonNull(customerType, "Customer type is required");
		Objects.requireNonNull(documentType, "Document type is required");
		Objects.requireNonNull(documentNumber, "Document number is required");
		Objects.requireNonNull(email, "Email is required");
		if (documentNumber.isBlank() || email.isBlank()) {
			throw new IllegalArgumentException("Document number and email must not be blank");
		}
	}

	public Customer apply(CustomerUpdate update) {
		return new Customer(id, customerType, documentType, documentNumber,
				update.firstName() != null ? update.firstName() : firstName,
				update.lastName() != null ? update.lastName() : lastName,
				update.businessName() != null ? update.businessName() : businessName,
				update.email() != null ? update.email() : email,
				update.phone() != null ? update.phone() : phone);
	}
}
