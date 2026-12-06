package com.bank.customer.infrastructure.persistence.mongo;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

public interface CustomerMongoRepository extends ReactiveMongoRepository<CustomerDocument, String> {
}
