package com.bank.customer.application.port.in;

import com.bank.customer.domain.Customer;
import com.bank.customer.domain.CustomerUpdate;
import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Single;

/**
 * Defines the customer operations exposed to inbound adapters.
 */
public interface CustomerUseCase {

	/**
	 * Registers a customer.
	 *
	 * @param customer customer data to persist
	 * @return the registered customer
	 */
	Single<Customer> create(Customer customer);

	/**
	 * Retrieves all registered customers as a reactive stream.
	 *
	 * @return a stream of customers
	 */
	Flowable<Customer> findAll();

	/**
	 * Retrieves a customer by its identifier.
	 *
	 * @param id customer identifier
	 * @return the matching customer, or an error if it does not exist
	 */
	Single<Customer> findById(String id);

	/**
	 * Applies the supplied partial changes to a customer.
	 *
	 * @param id customer identifier
	 * @param update fields to update
	 * @return the updated customer
	 */
	Single<Customer> update(String id, CustomerUpdate update);

	/**
	 * Removes a customer by its identifier.
	 *
	 * @param id customer identifier
	 * @return completion signal for the deletion
	 */
	Completable delete(String id);
}
