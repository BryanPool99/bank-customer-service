package com.bank.customer.application.port.in;

import com.bank.customer.domain.Customer;
import com.bank.customer.domain.CustomerUpdate;
import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Single;

public interface CustomerUseCase {

	Single<Customer> create(Customer customer);

	Flowable<Customer> findAll();

	Single<Customer> findById(String id);

	Single<Customer> update(String id, CustomerUpdate update);

	Completable delete(String id);
}
