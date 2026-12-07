package com.bank.customer.infrastructure.rest;

import com.bank.customer.domain.Customer;
import com.bank.customer.domain.CustomerSegment;
import com.bank.customer.domain.CustomerUpdate;
import com.bank.customer.domain.CustomerType;
import com.bank.customer.domain.DocumentType;
import com.bank.customer.infrastructure.rest.generated.model.CustomerRequest;
import com.bank.customer.infrastructure.rest.generated.model.CustomerResponse;
import com.bank.customer.infrastructure.rest.generated.model.CustomerUpdateRequest;
import org.springframework.stereotype.Component;

/**
 * Maps between generated REST models and customer domain objects.
 */
@Component
public class CustomerRestMapper {

	/**
	 * Converts a create request into a domain customer.
	 *
	 * @param request generated REST request
	 * @return customer without a persistence identifier
	 */
	public Customer toDomain(CustomerRequest request) {
		return new Customer(
				null,
				CustomerType.valueOf(request.getCustomerType().name()),
				request.getProfile() == null
						? CustomerSegment.STANDARD
						: CustomerSegment.valueOf(request.getProfile().name()),
				DocumentType.valueOf(request.getDocumentType().name()),
				request.getDocumentNumber(),
				request.getFirstName(),
				request.getLastName(),
				request.getBusinessName(),
				request.getEmail(),
				request.getPhone());
	}

	/**
	 * Converts a partial update request into a domain update value.
	 *
	 * @param request generated REST update request
	 * @return domain update value
	 */
	public CustomerUpdate toUpdate(CustomerUpdateRequest request) {
		return new CustomerUpdate(
				request.getFirstName(),
				request.getLastName(),
				request.getBusinessName(),
				request.getEmail(),
				request.getPhone());
	}

	/**
	 * Converts a domain customer into the generated REST response model.
	 *
	 * @param customer domain customer to expose
	 * @return generated API response
	 */
	public CustomerResponse toResponse(Customer customer) {
		CustomerResponse response = new CustomerResponse(
				CustomerResponse.CustomerTypeEnum.valueOf(customer.customerType().name()),
				CustomerResponse.DocumentTypeEnum.valueOf(customer.documentType().name()),
				customer.documentNumber(),
				customer.email());
		response.setId(customer.id());
		response.setProfile(CustomerResponse.ProfileEnum.valueOf(customer.segment().name()));
		response.setFirstName(customer.firstName());
		response.setLastName(customer.lastName());
		response.setBusinessName(customer.businessName());
		response.setPhone(customer.phone());
		return response;
	}
}
