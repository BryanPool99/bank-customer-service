package com.bank.customer.application.service;

import com.bank.customer.application.exception.CustomerNotFoundException;
import com.bank.customer.application.port.in.CustomerUseCase;
import com.bank.customer.application.port.out.CustomerPersistencePort;
import com.bank.customer.domain.Customer;
import com.bank.customer.domain.CustomerUpdate;
import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Maybe;
import io.reactivex.rxjava3.core.Single;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerService implements CustomerUseCase {

	private static final Logger log = LoggerFactory.getLogger(CustomerService.class);

	private final CustomerPersistencePort persistencePort;

	@Override
	public Single<Customer> create(Customer customer) {
		return persistencePort.save(customer)
				.doOnSuccess(saved -> log.info("Created customer id={}", saved.id()));
	}

	@Override
	public Flowable<Customer> findAll() {
		return persistencePort.findAll()
				.doOnComplete(() -> log.debug("Completed customer listing"));
	}

	@Override
	public Single<Customer> findById(String id) {
		return persistencePort.findById(id)
				.doOnSuccess(customer -> log.debug("Found customer id={}", customer.id()))
				.switchIfEmpty(Maybe.error(new CustomerNotFoundException(id)))
				.toSingle();
	}

	@Override
	public Single<Customer> update(String id, CustomerUpdate update) {
		return findById(id)
				.map(customer -> customer.apply(update))
				.flatMap(persistencePort::save)
				.doOnSuccess(updated -> log.info("Updated customer id={}", updated.id()));
	}

	@Override
	public Completable delete(String id) {
		return findById(id)
				.flatMapCompletable(customer -> persistencePort.deleteById(id))
				.doOnComplete(() -> log.info("Deleted customer id={}", id));
	}
}
