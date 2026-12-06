package com.bank.customer.infrastructure.persistence.mongo;

import com.bank.customer.application.exception.DuplicateCustomerDocumentException;
import com.bank.customer.application.port.out.CustomerPersistencePort;
import com.bank.customer.domain.Customer;
import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Maybe;
import io.reactivex.rxjava3.core.Single;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class CustomerPersistenceAdapter implements CustomerPersistencePort {

	private final CustomerMongoRepository repository;

	private final CustomerDocumentMapper mapper;

	@Override
	public Single<Customer> save(Customer customer) {
		return Single.fromPublisher(repository.save(mapper.toDocument(customer))
				.map(mapper::toDomain)
				.onErrorMap(DuplicateKeyException.class,
						exception -> new DuplicateCustomerDocumentException(customer.documentNumber())));
	}

	@Override
	public Flowable<Customer> findAll() {
		return Flowable.fromPublisher(repository.findAll().map(mapper::toDomain));
	}

	@Override
	public Maybe<Customer> findById(String id) {
		return Maybe.fromPublisher(repository.findById(id).map(mapper::toDomain));
	}

	@Override
	public Completable deleteById(String id) {
		return Completable.fromPublisher(repository.deleteById(id));
	}
}
