package com.bank.customer.domain;

/**
 * Holds the optional fields accepted when partially updating a customer.
 *
 * @param firstName new personal first name, or {@code null} to keep the current value
 * @param lastName new personal last name, or {@code null} to keep the current value
 * @param businessName new business name, or {@code null} to keep the current value
 * @param email new email address, or {@code null} to keep the current value
 * @param phone new phone number, or {@code null} to keep the current value
 */
public record CustomerUpdate(
		String firstName,
		String lastName,
		String businessName,
		String email,
		String phone) {
}
