package com.bank.customer.infrastructure.persistence.mongo;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.bank.customer.application.exception.DuplicateCustomerDocumentException;
import com.bank.customer.domain.Customer;
import com.bank.customer.domain.CustomerType;
import com.bank.customer.domain.DocumentType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DuplicateKeyException;
import reactor.core.publisher.Mono;

/**
 * Verifies mapping and error translation at the MongoDB adapter boundary.
 */
class CustomerPersistenceAdapterTest {

	private CustomerMongoRepository repository;

	private CustomerPersistenceAdapter adapter;

	/**
	 * Creates fresh repository doubles and the adapter before each test.
	 */
	@BeforeEach
	void setUp() {
		repository = mock(CustomerMongoRepository.class);
		adapter = new CustomerPersistenceAdapter(repository, new CustomerDocumentMapper());
	}

	/**
	 * Verifies a Mongo publisher is converted to an RxJava customer result.
	 */
	@Test
	void saveBridgesMongoPublisherToRxJavaSingle() {
		CustomerDocument document = document();
		when(repository.save(any(CustomerDocument.class))).thenReturn(Mono.just(document));

		adapter.save(customer())
				.test()
				.assertValue(saved -> "customer-1".equals(saved.id())
						&& "12345678".equals(saved.documentNumber()))
				.assertComplete()
				.assertNoErrors();
	}

	/**
	 * Verifies a Mongo unique-key violation becomes a domain duplicate error.
	 */
	@Test
	void saveMapsDuplicateMongoKeyToCustomerDocumentConflict() {
		when(repository.save(any(CustomerDocument.class)))
				.thenReturn(Mono.error(new DuplicateKeyException("duplicate document")));

		adapter.save(customer())
				.test()
				.assertError(DuplicateCustomerDocumentException.class);
	}

	/**
	 * Supplies a new customer for persistence tests.
	 *
	 * @return customer without a generated ID
	 */
	private Customer customer() {
		return new Customer(null, CustomerType.PERSONAL, DocumentType.DNI,
				"12345678", "Jane", "Doe", null, "jane@example.com", null);
	}

	/**
	 * Supplies the MongoDB document returned by the repository mock.
	 *
	 * @return persisted customer document
	 */
	private CustomerDocument document() {
		return new CustomerDocument("customer-1", CustomerType.PERSONAL, DocumentType.DNI,
				"12345678", "Jane", "Doe", null, "jane@example.com", null);
	}
}
