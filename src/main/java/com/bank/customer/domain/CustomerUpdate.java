package com.bank.customer.domain;

public record CustomerUpdate(
		String firstName,
		String lastName,
		String businessName,
		String email,
		String phone) {
}
