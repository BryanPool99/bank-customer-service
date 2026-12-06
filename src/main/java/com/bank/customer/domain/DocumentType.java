package com.bank.customer.domain;

/**
 * Lists the identity document types accepted by the customer domain.
 */
public enum DocumentType {
	/** Peruvian national identity document. */
	DNI,

	/** Foreign resident identity card. */
	CEX,

	/** Passport. */
	PASSPORT,

	/** Tax registration number. */
	RUC
}
