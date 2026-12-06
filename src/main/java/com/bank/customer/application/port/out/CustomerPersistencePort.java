package com.bank.customer.application.port.out;

import com.bank.customer.domain.Customer;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CustomerPersistencePort {

	Mono<Customer> save(Customer customer);

	Flux<Customer> findAll();

	Mono<Customer> findById(String id);

	Mono<Void> deleteById(String id);
}
