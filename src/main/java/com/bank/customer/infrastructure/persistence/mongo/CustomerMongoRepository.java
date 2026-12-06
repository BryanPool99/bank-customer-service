package com.bank.customer.infrastructure.persistence.mongo;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

/**
 * Spring Data repository for reactive customer document access.
 */
public interface CustomerMongoRepository extends ReactiveMongoRepository<CustomerDocument, String> {
}
