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

/**
 * Implements customer use cases using the persistence output port.
 */
@Service
@RequiredArgsConstructor
public class CustomerService implements CustomerUseCase {

	private static final Logger log = LoggerFactory.getLogger(CustomerService.class);

	private final CustomerPersistencePort persistencePort;

	/**
	 * Persists a customer and records the successful creation.
	 *
	 * @param customer customer to register
	 * @return the registered customer
	 */
	@Override
	public Single<Customer> create(Customer customer) {
		return persistencePort.save(customer)
				.doOnSuccess(saved -> log.info("Created customer id={}", saved.id()));
	}

	/**
	 * Streams all customers and records completion of the query.
	 *
	 * @return a stream of registered customers
	 */
	@Override
	public Flowable<Customer> findAll() {
		return persistencePort.findAll()
				.doOnComplete(() -> log.debug("Completed customer listing"));
	}

	/**
	 * Retrieves a customer or signals that the requested ID does not exist.
	 *
	 * @param id customer identifier
	 * @return the matching customer
	 */
	@Override
	public Single<Customer> findById(String id) {
		return persistencePort.findById(id)
				.doOnSuccess(customer -> log.debug("Found customer id={}", customer.id()))
				.switchIfEmpty(Maybe.error(new CustomerNotFoundException(id)))
				.toSingle();
	}

	/**
	 * Loads a customer, applies the partial update, and persists the result.
	 *
	 * @param id customer identifier
	 * @param update fields to update
	 * @return the updated customer
	 */
	@Override
	public Single<Customer> update(String id, CustomerUpdate update) {
		return findById(id)
				.map(customer -> customer.apply(update))
				.flatMap(persistencePort::save)
				.doOnSuccess(updated -> log.info("Updated customer id={}", updated.id()));
	}

	/**
	 * Deletes a customer after verifying that it exists.
	 *
	 * @param id customer identifier
	 * @return completion signal for the deletion
	 */
	@Override
	public Completable delete(String id) {
		return findById(id)
				.flatMapCompletable(customer -> persistencePort.deleteById(id))
				.doOnComplete(() -> log.info("Deleted customer id={}", id));
	}
}
