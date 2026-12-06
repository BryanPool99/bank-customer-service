package com.bank.customer;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Verifies that the Spring application context starts successfully.
 */
@SpringBootTest(properties = "spring.data.mongodb.auto-index-creation=false")
class CustomerServiceApplicationTests {

	/**
	 * Loads the application context and fails if bean configuration is invalid.
	 */
	@Test
	void contextLoads() {
	}

}
