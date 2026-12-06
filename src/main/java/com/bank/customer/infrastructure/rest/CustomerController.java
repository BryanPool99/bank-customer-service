package com.bank.customer.infrastructure.rest;

import com.bank.customer.application.port.in.CustomerUseCase;
import com.bank.customer.infrastructure.rest.generated.api.CustomersApi;
import com.bank.customer.infrastructure.rest.generated.model.CustomerRequest;
import com.bank.customer.infrastructure.rest.generated.model.CustomerResponse;
import com.bank.customer.infrastructure.rest.generated.model.CustomerUpdateRequest;
import io.reactivex.rxjava3.core.Single;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Adapts the generated customer REST API to application use cases.
 */
@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class CustomerController implements CustomersApi {

	private final CustomerUseCase customerUseCase;

	private final CustomerRestMapper mapper;

	/**
	 * Creates a customer from the HTTP request and returns the created resource.
	 *
	 * @param customerRequest customer data from the request body
	 * @return the created customer with HTTP status 201
	 */
	@Override
	public Single<ResponseEntity<CustomerResponse>> createCustomer(CustomerRequest customerRequest) {
		return Single.defer(() -> customerUseCase.create(mapper.toDomain(customerRequest)))
				.map(mapper::toResponse)
				.map(response -> ResponseEntity.status(HttpStatus.CREATED).body(response));
	}

	/**
	 * Deletes the customer identified by the path parameter.
	 *
	 * @param id customer identifier
	 * @return an empty response with HTTP status 204
	 */
	@Override
	public Single<ResponseEntity<Void>> deleteCustomer(String id) {
		return customerUseCase.delete(id)
				.andThen(Single.fromCallable(() -> ResponseEntity.noContent().build()));
	}

	/**
	 * Returns all customers in the API response format.
	 *
	 * @return the customer list with HTTP status 200
	 */
	@Override
	public Single<ResponseEntity<List<CustomerResponse>>> getAllCustomers() {
		return customerUseCase.findAll()
				.toList()
				.map(customers -> customers.stream().map(mapper::toResponse).toList())
				.map(ResponseEntity::ok);
	}

	/**
	 * Returns the customer matching the supplied identifier.
	 *
	 * @param id customer identifier
	 * @return the customer with HTTP status 200
	 */
	@Override
	public Single<ResponseEntity<CustomerResponse>> getCustomerById(String id) {
		return customerUseCase.findById(id)
				.map(mapper::toResponse)
				.map(ResponseEntity::ok);
	}

	/**
	 * Applies the request's non-null fields to the identified customer.
	 *
	 * @param id customer identifier
	 * @param customerUpdateRequest partial customer changes
	 * @return the updated customer with HTTP status 200
	 */
	@Override
	public Single<ResponseEntity<CustomerResponse>> patchCustomer(
			String id,
			CustomerUpdateRequest customerUpdateRequest) {
		return Single.defer(() -> customerUseCase.update(id, mapper.toUpdate(customerUpdateRequest)))
				.map(mapper::toResponse)
				.map(ResponseEntity::ok);
	}
}
