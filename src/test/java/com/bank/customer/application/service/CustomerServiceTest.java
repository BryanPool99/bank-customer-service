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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

class CustomerServiceTest {

	private CustomerPersistencePort persistencePort;

	private CustomerService service;

	@BeforeEach
	void setUp() {
		persistencePort = mock(CustomerPersistencePort.class);
		service = new CustomerService(persistencePort);
	}

	@Test
	void updateChangesProvidedFieldsAndPreservesOmittedFields() {
		Customer current = customer();
		when(persistencePort.findById("customer-1")).thenReturn(Mono.just(current));
		when(persistencePort.save(any(Customer.class)))
				.thenAnswer(invocation -> Mono.just(invocation.getArgument(0)));

		StepVerifier.create(service.update("customer-1",
						new CustomerUpdate("Updated", null, null, null, null)))
				.assertNext(updated -> {
					org.junit.jupiter.api.Assertions.assertEquals("Updated", updated.firstName());
					org.junit.jupiter.api.Assertions.assertEquals("Doe", updated.lastName());
					org.junit.jupiter.api.Assertions.assertEquals("customer@example.com", updated.email());
				})
				.verifyComplete();

		verify(persistencePort).save(any(Customer.class));
	}

	@Test
	void findByIdEmitsNotFoundWhenCustomerDoesNotExist() {
		when(persistencePort.findById("missing")).thenReturn(Mono.empty());

		StepVerifier.create(service.findById("missing"))
				.expectError(CustomerNotFoundException.class)
				.verify();
	}

	private Customer customer() {
		return new Customer("customer-1", CustomerType.PERSONAL, DocumentType.DNI,
				"12345678", "Jane", "Doe", null, "customer@example.com", "987654321");
	}
}
