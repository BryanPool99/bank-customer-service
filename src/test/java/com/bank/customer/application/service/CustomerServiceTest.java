package com.bank.customer.application.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.bank.customer.application.exception.CustomerNotFoundException;
import com.bank.customer.application.port.out.CustomerPersistencePort;
import com.bank.customer.domain.Customer;
import com.bank.customer.domain.CustomerType;
import com.bank.customer.domain.CustomerUpdate;
import com.bank.customer.domain.DocumentType;
import io.reactivex.rxjava3.core.Maybe;
import io.reactivex.rxjava3.core.Single;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Verifies the customer use cases independently of their persistence adapter.
 */
class CustomerServiceTest {

	private CustomerPersistencePort persistencePort;

	private CustomerService service;

	/**
	 * Creates fresh test doubles before each use-case test.
	 */
	@BeforeEach
	void setUp() {
		persistencePort = mock(CustomerPersistencePort.class);
		service = new CustomerService(persistencePort);
	}

	/**
	 * Verifies partial updates replace supplied fields and preserve omitted ones.
	 */
	@Test
	void updateChangesProvidedFieldsAndPreservesOmittedFields() {
		Customer current = customer();
		when(persistencePort.findById("customer-1")).thenReturn(Maybe.just(current));
		when(persistencePort.save(any(Customer.class)))
				.thenAnswer(invocation -> Single.just(invocation.<Customer>getArgument(0)));

		service.update("customer-1", new CustomerUpdate("Updated", null, null, null, null))
				.test()
				.assertValue(updated -> "Updated".equals(updated.firstName())
						&& "Doe".equals(updated.lastName())
						&& "customer@example.com".equals(updated.email()))
				.assertComplete()
				.assertNoErrors();

		verify(persistencePort).save(any(Customer.class));
	}

	/**
	 * Verifies looking up an absent customer signals the domain not-found error.
	 */
	@Test
	void findByIdEmitsNotFoundWhenCustomerDoesNotExist() {
		when(persistencePort.findById("missing")).thenReturn(Maybe.empty());

		service.findById("missing")
				.test()
				.assertError(CustomerNotFoundException.class);
	}

	/**
	 * Supplies a customer with values used by the use-case tests.
	 *
	 * @return sample customer
	 */
	private Customer customer() {
		return new Customer("customer-1", CustomerType.PERSONAL, DocumentType.DNI,
				"12345678", "Jane", "Doe", null, "customer@example.com", "987654321");
	}
}
