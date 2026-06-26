# REST API Security and Validation Framework

This is a complete Spring Boot RESTful application demonstrating advanced exception handling and input validation mechanisms.

## Project Objective
Build a robust REST API system where:
- User inputs are validated before processing.
- Invalid requests return structured error messages.
- Exceptions are handled globally using `@ControllerAdvice`.
- APIs follow REST standards and return JSON responses.

## Technology Stack
- **Backend:** Spring Boot 3.2.5
- **Language:** Java 17
- **Database:** MySQL
- **ORM:** Spring Data JPA + Hibernate
- **Build Tool:** Maven
- **Documentation:** Swagger/OpenAPI 3

## Architecture Diagram

```mermaid
graph TD
    Client[Client / Postman] <--> Controller[ProductController]
    Controller <--> Service[ProductService]
    Service <--> Repository[ProductRepository]
    Repository <--> DB[(MySQL Database)]
    
    Controller -- Validation Errors --> GlobalExceptionHandler
    Service -- Custom Exceptions --> GlobalExceptionHandler
    GlobalExceptionHandler -- Structured JSON --> Client
```

## Project Structure
- `com.example.restapi.controller`: REST Controllers.
- `com.example.restapi.service`: Business logic layer.
- `com.example.restapi.repository`: Data access layer.
- `com.example.restapi.entity`: Database entities with validation.
- `com.example.restapi.exception`: Custom exceptions and global error handler.

## Setup Instructions

1. **MySQL Setup**:
   - Create a database named `restapi_db`.
   - Update `src/main/resources/application.properties` with your MySQL credentials.

2. **Build and Run**:
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

3. **API Documentation**:
   - Access Swagger UI at: `http://localhost:8080/swagger-ui.html`

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/products` | Get all products |
| GET | `/api/products/{id}` | Get product by ID |
| POST | `/api/products` | Create new product (Validates input) |
| PUT | `/api/products/{id}` | Update product (Validates input) |
| DELETE | `/api/products/{id}` | Delete product |

## Validation & Exception Handling Example

### Validation Error (POST/PUT)
If a request body is invalid:
```json
{
  "timestamp": "2026-05-10T21:55:00",
  "status": 400,
  "error": "Validation Error",
  "message": "Invalid input data",
  "path": "/api/products",
  "validationErrors": {
    "name": "Product name is required",
    "price": "Price must be greater than zero"
  }
}
```

### Resource Not Found
If a product with a specific ID does not exist:
```json
{
  "timestamp": "2026-05-10T21:55:00",
  "status": 404,
  "error": "Resource Not Found",
  "message": "Product not found with id: 99",
  "path": "/api/products/99"
}
```
