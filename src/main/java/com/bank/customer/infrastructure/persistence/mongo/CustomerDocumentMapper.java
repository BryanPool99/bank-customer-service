package com.bank.customer.infrastructure.persistence.mongo;

import com.bank.customer.domain.Customer;
import org.springframework.stereotype.Component;

/**
 * Maps between the customer domain and its MongoDB document representation.
 */
@Component
public class CustomerDocumentMapper {

	/**
	 * Converts a domain customer into a MongoDB document.
	 *
	 * @param customer domain customer to convert
	 * @return MongoDB document
	 */
	public CustomerDocument toDocument(Customer customer) {
		return new CustomerDocument(
				customer.id(),
				customer.customerType(),
				customer.segment(),
				customer.documentType(),
				customer.documentNumber(),
				customer.firstName(),
				customer.lastName(),
				customer.businessName(),
				customer.email(),
				customer.phone());
	}

	/**
	 * Converts a MongoDB document into a domain customer.
	 *
	 * @param document persisted customer document
	 * @return domain customer
	 */
	public Customer toDomain(CustomerDocument document) {
		return new Customer(
				document.getId(),
				document.getCustomerType(),
				document.getSegment(),
				document.getDocumentType(),
				document.getDocumentNumber(),
				document.getFirstName(),
				document.getLastName(),
				document.getBusinessName(),
				document.getEmail(),
				document.getPhone());
	}
}
