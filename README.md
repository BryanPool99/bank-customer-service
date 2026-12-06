# Bank Customer Service

Reactive Spring Boot microservice for managing personal and business customers. It uses RxJava 3 for application and REST flows, MongoDB as its isolated data store, and follows a hexagonal structure: domain, application ports/use cases, and REST/MongoDB adapters. The MongoDB adapter bridges Spring Data's reactive publishers to RxJava.

## Requirements

- Java 17
- MongoDB
- Maven Wrapper included in this repository
- Config Server is optional for local startup; service configuration can be supplied through environment variables or `bank-config-repo`.

## Configuration

Relevant configuration keys:

- `CONFIG_SERVER_URL` (default `http://localhost:8888`)
- `CUSTOMER_SERVER_PORT` (default `8081`)

The API base path is `/api/v1`. MongoDB creates a unique index for `documentNumber` to enforce the duplicate-document rule.
For local development, MongoDB runs without authentication on `127.0.0.1:27017`; do not use this setup on a network-accessible or production environment.
Application logs use Logback on the console: successful writes are `INFO`, reads are `DEBUG`, expected request rejections are `WARN`, and unexpected errors are `ERROR`. The pattern includes trace/span MDC fields when available.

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
