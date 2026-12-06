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

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class CustomerController implements CustomersApi {

	private final CustomerUseCase customerUseCase;

	private final CustomerRestMapper mapper;

	@Override
	public Single<ResponseEntity<CustomerResponse>> createCustomer(CustomerRequest customerRequest) {
		return Single.defer(() -> customerUseCase.create(mapper.toDomain(customerRequest)))
				.map(mapper::toResponse)
				.map(response -> ResponseEntity.status(HttpStatus.CREATED).body(response));
	}

	@Override
	public Single<ResponseEntity<Void>> deleteCustomer(String id) {
		return customerUseCase.delete(id)
				.andThen(Single.fromCallable(() -> ResponseEntity.noContent().build()));
	}

	@Override
	public Single<ResponseEntity<List<CustomerResponse>>> getAllCustomers() {
		return customerUseCase.findAll()
				.map(mapper::toResponse)
				.toList()
				.map(ResponseEntity::ok);
	}

	@Override
	public Single<ResponseEntity<CustomerResponse>> getCustomerById(String id) {
		return customerUseCase.findById(id)
				.map(mapper::toResponse)
				.map(ResponseEntity::ok);
	}

	@Override
	public Single<ResponseEntity<CustomerResponse>> patchCustomer(
			String id,
			CustomerUpdateRequest customerUpdateRequest) {
		return Single.defer(() -> customerUseCase.update(id, mapper.toUpdate(customerUpdateRequest)))
				.map(mapper::toResponse)
				.map(ResponseEntity::ok);
	}
}
