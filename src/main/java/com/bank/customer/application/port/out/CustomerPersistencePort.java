package com.bank.customer.application.port.out;

import com.bank.customer.domain.Customer;
import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Maybe;
import io.reactivex.rxjava3.core.Single;

public interface CustomerPersistencePort {

	Single<Customer> save(Customer customer);

	Flowable<Customer> findAll();

	Maybe<Customer> findById(String id);

	Completable deleteById(String id);
}
