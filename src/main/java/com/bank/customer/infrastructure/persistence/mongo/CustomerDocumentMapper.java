package com.bank.customer.infrastructure.persistence.mongo;

import com.bank.customer.domain.Customer;
import org.springframework.stereotype.Component;

@Component
public class CustomerDocumentMapper {

	public CustomerDocument toDocument(Customer customer) {
		return new CustomerDocument(
				customer.id(),
				customer.customerType(),
				customer.documentType(),
				customer.documentNumber(),
				customer.firstName(),
				customer.lastName(),
				customer.businessName(),
				customer.email(),
				customer.phone());
	}

	public Customer toDomain(CustomerDocument document) {
		return new Customer(
				document.getId(),
				document.getCustomerType(),
				document.getDocumentType(),
				document.getDocumentNumber(),
				document.getFirstName(),
				document.getLastName(),
				document.getBusinessName(),
				document.getEmail(),
				document.getPhone());
	}
}
