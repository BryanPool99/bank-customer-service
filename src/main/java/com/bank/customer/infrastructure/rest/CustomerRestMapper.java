package com.bank.customer.infrastructure.rest;

import com.bank.customer.domain.Customer;
import com.bank.customer.domain.CustomerUpdate;
import com.bank.customer.domain.CustomerType;
import com.bank.customer.domain.DocumentType;
import com.bank.customer.infrastructure.rest.generated.model.CustomerRequest;
import com.bank.customer.infrastructure.rest.generated.model.CustomerResponse;
import com.bank.customer.infrastructure.rest.generated.model.CustomerUpdateRequest;
import org.springframework.stereotype.Component;

@Component
public class CustomerRestMapper {

	public Customer toDomain(CustomerRequest request) {
		return new Customer(
				null,
				CustomerType.valueOf(request.getCustomerType().name()),
				DocumentType.valueOf(request.getDocumentType().name()),
				request.getDocumentNumber(),
				request.getFirstName(),
				request.getLastName(),
				request.getBusinessName(),
				request.getEmail(),
				request.getPhone());
	}

	public CustomerUpdate toUpdate(CustomerUpdateRequest request) {
		return new CustomerUpdate(
				request.getFirstName(),
				request.getLastName(),
				request.getBusinessName(),
				request.getEmail(),
				request.getPhone());
	}

	public CustomerResponse toResponse(Customer customer) {
		CustomerResponse response = new CustomerResponse(
				CustomerResponse.CustomerTypeEnum.valueOf(customer.customerType().name()),
				CustomerResponse.DocumentTypeEnum.valueOf(customer.documentType().name()),
				customer.documentNumber(),
				customer.email());
		response.setId(customer.id());
		response.setFirstName(customer.firstName());
		response.setLastName(customer.lastName());
		response.setBusinessName(customer.businessName());
		response.setPhone(customer.phone());
		return response;
	}
}
