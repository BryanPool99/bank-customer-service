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

class CustomerPersistenceAdapterTest {

	private CustomerMongoRepository repository;

	private CustomerPersistenceAdapter adapter;

	@BeforeEach
	void setUp() {
		repository = mock(CustomerMongoRepository.class);
		adapter = new CustomerPersistenceAdapter(repository, new CustomerDocumentMapper());
	}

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

	@Test
	void saveMapsDuplicateMongoKeyToCustomerDocumentConflict() {
		when(repository.save(any(CustomerDocument.class)))
				.thenReturn(Mono.error(new DuplicateKeyException("duplicate document")));

		adapter.save(customer())
				.test()
				.assertError(DuplicateCustomerDocumentException.class);
	}

	private Customer customer() {
		return new Customer(null, CustomerType.PERSONAL, DocumentType.DNI,
				"12345678", "Jane", "Doe", null, "jane@example.com", null);
	}

	private CustomerDocument document() {
		return new CustomerDocument("customer-1", CustomerType.PERSONAL, DocumentType.DNI,
				"12345678", "Jane", "Doe", null, "jane@example.com", null);
	}
}
