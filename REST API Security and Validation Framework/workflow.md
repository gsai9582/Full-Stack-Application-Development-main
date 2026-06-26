# Workflow Explanation

## 1. Request Processing Workflow
This section explains how a request flows through the system, specifically focusing on validation and error handling.

### Success Scenario (POST /api/products)
1. **Request Received**: Client sends a JSON payload to the `/api/products` endpoint.
2. **Validation**: Spring MVC sees the `@Valid` annotation and validates the JSON against the `Product` entity constraints (e.g., `name` is not blank).
3. **Controller Entry**: If validation passes, the `ProductController.createProduct()` method is called.
4. **Service Execution**: The controller calls `ProductService.createProduct()`.
5. **Persistence**: The service calls `ProductRepository.save()`, which inserts the record into MySQL.
6. **Response**: A `201 Created` status is returned with the saved object in JSON format.

### Validation Failure Scenario
1. **Request Received**: Client sends invalid data (e.g., `price = -5`).
2. **Validation Interception**: Spring's validation engine detects the `@Positive` constraint violation.
3. **Exception Thrown**: A `MethodArgumentNotValidException` is thrown before the controller method is even executed.
4. **Global Handling**: `GlobalExceptionHandler.handleValidationExceptions()` catches the exception.
5. **Error Mapping**: The handler extracts all field-level errors and builds a structured `ErrorResponse`.
6. **Response**: A `400 Bad Request` status is returned with the detailed JSON error map.

### Resource Not Found Scenario (GET /api/products/99)
1. **Request Received**: Client requests an ID that doesn't exist.
2. **Controller Entry**: `ProductController.getProductById(99)` is called.
3. **Service Execution**: `ProductService.getProductById(99)` is called.
4. **Repository Check**: The repository returns an empty `Optional`.
5. **Exception Thrown**: The service throws a custom `ResourceNotFoundException`.
6. **Global Handling**: `GlobalExceptionHandler.handleResourceNotFoundException()` catches it.
7. **Response**: A `404 Not Found` status is returned with a structured JSON error message.

## 2. Developer Workflow
1. **Setup**: Clone project and configure MySQL in `application.properties`.
2. **Build**: Run `mvn clean install` to download dependencies and compile.
3. **Run**: Start the server using `mvn spring-boot:run`.
4. **Test**: Use Swagger UI or Postman to verify endpoints and validation logic.
