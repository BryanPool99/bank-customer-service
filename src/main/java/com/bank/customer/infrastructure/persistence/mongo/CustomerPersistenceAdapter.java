package com.bank.customer.infrastructure.persistence.mongo;

import com.bank.customer.application.exception.DuplicateCustomerDocumentException;
import com.bank.customer.application.port.out.CustomerPersistencePort;
import com.bank.customer.domain.Customer;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
@RequiredArgsConstructor
public class CustomerPersistenceAdapter implements CustomerPersistencePort {

	private final CustomerMongoRepository repository;

	private final CustomerDocumentMapper mapper;

	@Override
	public Mono<Customer> save(Customer customer) {
		return repository.save(mapper.toDocument(customer))
				.map(mapper::toDomain)
				.onErrorMap(DuplicateKeyException.class,
						exception -> new DuplicateCustomerDocumentException(customer.documentNumber()));
	}

	@Override
	public Flux<Customer> findAll() {
		return repository.findAll().map(mapper::toDomain);
	}

	@Override
	public Mono<Customer> findById(String id) {
		return repository.findById(id).map(mapper::toDomain);
	}

	@Override
	public Mono<Void> deleteById(String id) {
		return repository.deleteById(id);
	}
}
