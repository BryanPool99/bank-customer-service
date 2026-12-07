package com.bank.customer.infrastructure.rest;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

import com.bank.customer.application.exception.CustomerNotFoundException;
import com.bank.customer.application.port.in.CustomerUseCase;
import com.bank.customer.domain.Customer;
import com.bank.customer.domain.CustomerSegment;
import com.bank.customer.domain.CustomerType;
import com.bank.customer.domain.DocumentType;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Single;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webflux.test.autoconfigure.WebFluxTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;

/**
 * Verifies the customer HTTP routes and their response representations.
 */
@WebFluxTest(
		controllers = CustomerController.class,
		properties = "spring.cloud.config.enabled=false")
@Import({CustomerRestMapper.class, CustomerExceptionHandler.class})
class CustomerControllerTest {

	@Autowired
	private WebTestClient webTestClient;

	@MockitoBean
	private CustomerUseCase customerUseCase;

	/**
	 * Verifies customer creation through the generated OpenAPI route.
	 */
	@Test
	void createCustomerUsesOpenApiRouteAndReturnsCreatedResponse() {
		when(customerUseCase.create(any())).thenReturn(Single.just(customer()));

		webTestClient.post()
				.uri("/api/v1/customers")
				.contentType(MediaType.APPLICATION_JSON)
				.bodyValue("""
						{
						  "customerType": "PERSONAL",
						  "documentType": "DNI",
						  "documentNumber": "12345678",
						  "email": "jane@example.com"
						}
						""")
				.exchange()
				.expectStatus().isCreated()
				.expectBody()
				.jsonPath("$.id").isEqualTo("customer-1")
				.jsonPath("$.documentNumber").isEqualTo("12345678");
	}

	@Test
	void createCustomerMapsVipProfile() {
		when(customerUseCase.create(any())).thenReturn(Single.just(customer()));

		webTestClient.post()
				.uri("/api/v1/customers")
				.contentType(MediaType.APPLICATION_JSON)
				.bodyValue("""
						{
						  "customerType": "PERSONAL",
						  "profile": "VIP",
						  "documentType": "DNI",
						  "documentNumber": "12345678",
						  "email": "jane@example.com"
						}
						""")
				.exchange()
				.expectStatus().isCreated();

		ArgumentCaptor<Customer> customerCaptor = ArgumentCaptor.forClass(Customer.class);
		verify(customerUseCase).create(customerCaptor.capture());
		org.junit.jupiter.api.Assertions.assertEquals(
				CustomerSegment.VIP, customerCaptor.getValue().segment());
	}

	/**
	 * Verifies a missing customer is returned as HTTP 404.
	 */
	@Test
	void getMissingCustomerReturnsNotFound() {
		when(customerUseCase.findById("missing"))
				.thenReturn(Single.error(new CustomerNotFoundException("missing")));

		webTestClient.get()
				.uri("/api/v1/customers/missing")
				.exchange()
				.expectStatus().isNotFound();
	}

	/**
	 * Verifies that the list route returns domain customers as API models.
	 */
	@Test
	void getAllCustomersReturnsMappedCustomerList() {
		when(customerUseCase.findAll()).thenReturn(Flowable.just(customer()));

		webTestClient.get()
				.uri("/api/v1/customers")
				.exchange()
				.expectStatus().isOk()
				.expectBody()
				.jsonPath("$[0].id").isEqualTo("customer-1")
				.jsonPath("$[0].email").isEqualTo("jane@example.com");
	}

	/**
	 * Supplies a representative customer for controller tests.
	 *
	 * @return sample customer
	 */
	private Customer customer() {
		return new Customer("customer-1", CustomerType.PERSONAL, DocumentType.DNI,
				"12345678", "Jane", "Doe", null, "jane@example.com", null);
	}
}
