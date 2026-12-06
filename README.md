# Bank Customer Service

Reactive Spring Boot microservice for managing personal and business customers. It uses RxJava 3 for application and REST flows, MongoDB as its isolated data store, and follows a hexagonal structure: domain, application ports/use cases, and REST/MongoDB adapters. The MongoDB adapter bridges Spring Data's reactive publishers to RxJava.

## Requirements

- Java 17
- MongoDB
- Maven Wrapper included in this repository
- The Config Server and `bank-config-repo` provide the service's runtime configuration.

## Configuration

The service name and Config Server import are the only application bootstrap settings kept in this repository. The listening port, MongoDB URI, and MongoDB index setting are managed in `bank-config-repo/customer-service.yml`.

For local development, the shared configuration defaults to port `8081` and MongoDB at `mongodb://localhost:27017/db_customers`. Override values with environment variables such as `CONFIG_SERVER_URL`, `CUSTOMER_SERVER_PORT`, and `MONGODB_CUSTOMER_URI`; do not commit credentials or environment-specific secrets.

The API base path is `/api/v1`. MongoDB creates a unique index for `documentNumber` to enforce the duplicate-document rule.
For local development, MongoDB runs without authentication on `127.0.0.1:27017`; do not use this setup on a network-accessible or production environment.
Application logs use Logback on the console: successful writes are `INFO`, reads are `DEBUG`, expected request rejections are `WARN`, and unexpected errors are `ERROR`. The pattern includes trace/span MDC fields when available.

## Recommendations and implementation order

- The required customer CRUD operations are implemented from the OpenAPI contract: create, list, find by ID, partial update, and delete.
- Complete the required functionality before starting optional features. Add optional features only when they are listed in the assignment, beginning with the simplest ones; no unrequested optional behavior is added here.
- Keep environment-specific settings in the Config Server repository or environment variables, not in application logic or committed secrets.
- Handwritten production classes and methods document their responsibilities and contracts with Javadoc. Generated OpenAPI sources are not edited.
- Lambdas and method references are used with RxJava `Single`, `Maybe`, `Completable`, and `Flowable`; Java Stream is used to map the materialized customer list for the list endpoint.
- Source code is maintained in the GitHub repository: https://github.com/BryanPool99/bank-customer-service

## OpenAPI code generation

The contract is `src/main/resources/openapi/customer-service-openapi.yml`. The Maven OpenAPI Generator plugin generates RxJava API interfaces and request/response models during `generate-sources`; generated files live under `target/` and must not be edited manually.

```powershell
.\mvnw.cmd clean generate-sources
```

Implementations of the generated API interfaces, application use cases, and persistence adapters remain handwritten.

## Run and test

Start the Config Server and MongoDB if using the shared configuration, then run:

```powershell
.\mvnw.cmd spring-boot:run
.\mvnw.cmd test
```

The API contract documents create, list, find-by-id, partial update, and delete operations under `/api/v1/customers`.
