package com.bank.customer.infrastructure.persistence.mongo;

import com.bank.customer.domain.CustomerType;
import com.bank.customer.domain.CustomerSegment;
import com.bank.customer.domain.DocumentType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.annotation.Id;

/**
 * MongoDB representation of a customer document.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "customers")
public class CustomerDocument {

	@Id
	private String id;

	private CustomerType customerType;

	private CustomerSegment segment;

	private DocumentType documentType;

	@Indexed(unique = true)
	private String documentNumber;

	private String firstName;

	private String lastName;

	private String businessName;

	private String email;

	private String phone;

	public CustomerDocument(
			String id,
			CustomerType customerType,
			DocumentType documentType,
			String documentNumber,
			String firstName,
			String lastName,
			String businessName,
			String email,
			String phone) {
		this(id, customerType, null, documentType, documentNumber,
				firstName, lastName, businessName, email, phone);
	}
}
