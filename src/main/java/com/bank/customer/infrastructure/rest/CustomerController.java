package com.bank.customer.infrastructure.rest;

import com.bank.customer.application.port.in.CustomerUseCase;
import com.bank.customer.infrastructure.rest.generated.api.CustomersApi;
import com.bank.customer.infrastructure.rest.generated.model.CustomerRequest;
import com.bank.customer.infrastructure.rest.generated.model.CustomerResponse;
import com.bank.customer.infrastructure.rest.generated.model.CustomerUpdateRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class CustomerController implements CustomersApi {

	private final CustomerUseCase customerUseCase;

	private final CustomerRestMapper mapper;

	@Override
	public Mono<ResponseEntity<CustomerResponse>> createCustomer(
			Mono<CustomerRequest> customerRequest,
			ServerWebExchange exchange) {
		return customerRequest
				.map(mapper::toDomain)
				.flatMap(customerUseCase::create)
				.map(mapper::toResponse)
				.map(response -> ResponseEntity.status(HttpStatus.CREATED).body(response));
	}

	@Override
	public Mono<ResponseEntity<Void>> deleteCustomer(String id, ServerWebExchange exchange) {
		return customerUseCase.delete(id)
				.thenReturn(ResponseEntity.noContent().build());
	}

	@Override
	public Mono<ResponseEntity<Flux<CustomerResponse>>> getAllCustomers(ServerWebExchange exchange) {
		Flux<CustomerResponse> customers = customerUseCase.findAll().map(mapper::toResponse);
		return Mono.just(ResponseEntity.ok(customers));
	}

	@Override
	public Mono<ResponseEntity<CustomerResponse>> getCustomerById(String id, ServerWebExchange exchange) {
		return customerUseCase.findById(id)
				.map(mapper::toResponse)
				.map(ResponseEntity::ok);
	}

	@Override
	public Mono<ResponseEntity<CustomerResponse>> patchCustomer(
			String id,
			Mono<CustomerUpdateRequest> customerUpdateRequest,
			ServerWebExchange exchange) {
		return customerUpdateRequest
				.map(mapper::toUpdate)
				.flatMap(update -> customerUseCase.update(id, update))
				.map(mapper::toResponse)
				.map(ResponseEntity::ok);
	}
}
