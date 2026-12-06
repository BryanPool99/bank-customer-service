package com.bank.customer.application.port.out;

import com.bank.customer.domain.Customer;
import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Maybe;
import io.reactivex.rxjava3.core.Single;

/**
 * Defines persistence operations required by the customer application.
 */
public interface CustomerPersistencePort {

	/**
	 * Stores a customer, creating or replacing its persisted representation.
	 *
	 * @param customer customer to store
	 * @return the stored customer
	 */
	Single<Customer> save(Customer customer);

	/**
	 * Retrieves all stored customers as a reactive stream.
	 *
	 * @return a stream of customers
	 */
	Flowable<Customer> findAll();

	/**
	 * Looks up a customer by its identifier.
	 *
	 * @param id customer identifier
	 * @return the customer if present, otherwise an empty result
	 */
	Maybe<Customer> findById(String id);

	/**
	 * Deletes a customer by its identifier.
	 *
	 * @param id customer identifier
	 * @return completion signal for the deletion
	 */
	Completable deleteById(String id);
}
