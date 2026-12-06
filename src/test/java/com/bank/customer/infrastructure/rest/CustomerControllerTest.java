package com.bank.customer.infrastructure.rest;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.bank.customer.application.exception.CustomerNotFoundException;
import com.bank.customer.application.port.in.CustomerUseCase;
import com.bank.customer.domain.Customer;
import com.bank.customer.domain.CustomerType;
import com.bank.customer.domain.DocumentType;
import io.reactivex.rxjava3.core.Single;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webflux.test.autoconfigure.WebFluxTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;

@WebFluxTest(
		controllers = CustomerController.class,
		properties = "spring.cloud.config.enabled=false")
@Import({CustomerRestMapper.class, CustomerExceptionHandler.class})
class CustomerControllerTest {

	@Autowired
	private WebTestClient webTestClient;

	@MockitoBean
	private CustomerUseCase customerUseCase;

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
	void getMissingCustomerReturnsNotFound() {
		when(customerUseCase.findById("missing"))
				.thenReturn(Single.error(new CustomerNotFoundException("missing")));

		webTestClient.get()
				.uri("/api/v1/customers/missing")
				.exchange()
				.expectStatus().isNotFound();
	}

	private Customer customer() {
		return new Customer("customer-1", CustomerType.PERSONAL, DocumentType.DNI,
				"12345678", "Jane", "Doe", null, "jane@example.com", null);
	}
}
