package com.bank.customer.application.service;

import com.bank.customer.application.exception.CustomerNotFoundException;
import com.bank.customer.application.port.in.CustomerUseCase;
import com.bank.customer.application.port.out.CustomerPersistencePort;
import com.bank.customer.domain.Customer;
import com.bank.customer.domain.CustomerUpdate;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class CustomerService implements CustomerUseCase {

	private final CustomerPersistencePort persistencePort;

	@Override
	public Mono<Customer> create(Customer customer) {
		return persistencePort.save(customer);
	}

	@Override
	public Flux<Customer> findAll() {
		return persistencePort.findAll();
	}

	@Override
	public Mono<Customer> findById(String id) {
		return persistencePort.findById(id)
				.switchIfEmpty(Mono.error(new CustomerNotFoundException(id)));
	}

	@Override
	public Mono<Customer> update(String id, CustomerUpdate update) {
		return findById(id)
				.map(customer -> customer.apply(update))
				.flatMap(persistencePort::save);
	}

	@Override
	public Mono<Void> delete(String id) {
		return findById(id).flatMap(customer -> persistencePort.deleteById(id));
	}
}
