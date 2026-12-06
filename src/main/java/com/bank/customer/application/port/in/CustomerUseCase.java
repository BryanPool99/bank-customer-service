package com.bank.customer.application.port.in;

import com.bank.customer.domain.Customer;
import com.bank.customer.domain.CustomerUpdate;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CustomerUseCase {

	Mono<Customer> create(Customer customer);

	Flux<Customer> findAll();

	Mono<Customer> findById(String id);

	Mono<Customer> update(String id, CustomerUpdate update);

	Mono<Void> delete(String id);
}
