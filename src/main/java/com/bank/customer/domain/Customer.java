package com.bank.customer.domain;

import java.util.Objects;

/**
 * Represents a customer in the domain, independent of persistence and transport.
 *
 * @param id customer identifier, or {@code null} before persistence
 * @param customerType personal or business classification
 * @param documentType type of identity document
 * @param documentNumber identity document number
 * @param firstName personal first name, when applicable
 * @param lastName personal last name, when applicable
 * @param businessName registered business name, when applicable
 * @param email contact email address
 * @param phone contact phone number
 */
public record Customer(
		String id,
		CustomerType customerType,
		CustomerSegment segment,
		DocumentType documentType,
		String documentNumber,
		String firstName,
		String lastName,
		String businessName,
		String email,
		String phone) {

	/**
	 * Validates the mandatory domain attributes.
	 *
	 * @throws NullPointerException if a required attribute is null
	 * @throws IllegalArgumentException if the document number or email is blank
	 */
	public Customer {
		Objects.requireNonNull(customerType, "Customer type is required");
		segment = segment == null ? CustomerSegment.STANDARD : segment;
		if ((segment == CustomerSegment.VIP && customerType != CustomerType.PERSONAL)
				|| (segment == CustomerSegment.PYME && customerType != CustomerType.BUSINESS)) {
			throw new IllegalArgumentException("Customer segment is not compatible with customer type");
		}
		Objects.requireNonNull(documentType, "Document type is required");
		Objects.requireNonNull(documentNumber, "Document number is required");
		Objects.requireNonNull(email, "Email is required");
		if (documentNumber.isBlank() || email.isBlank()) {
			throw new IllegalArgumentException("Document number and email must not be blank");
		}
	}

	public Customer(
			String id,
			CustomerType customerType,
			DocumentType documentType,
			String documentNumber,
			String firstName,
			String lastName,
			String businessName,
			String email,
			String phone) {
		this(id, customerType, CustomerSegment.STANDARD, documentType, documentNumber,
				firstName, lastName, businessName, email, phone);
	}

	/**
	 * Creates a new customer with non-null update fields replacing their current values.
	 *
	 * @param update partial customer changes
	 * @return a new customer containing the applied changes
	 */
	public Customer apply(CustomerUpdate update) {
		return new Customer(id, customerType, segment, documentType, documentNumber,
				update.firstName() != null ? update.firstName() : firstName,
				update.lastName() != null ? update.lastName() : lastName,
				update.businessName() != null ? update.businessName() : businessName,
				update.email() != null ? update.email() : email,
				update.phone() != null ? update.phone() : phone);
	}
}
