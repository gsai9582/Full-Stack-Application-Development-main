# System Architecture

## Layered Architecture
The application follows a standard N-tier layered architecture to ensure separation of concerns, maintainability, and scalability.

```mermaid
graph TD
    subgraph Client Layer
        Postman[Postman / Browser]
        Swagger[Swagger UI]
    end

    subgraph API Layer
        Controller[ProductController]
        ExceptionHandler[GlobalExceptionHandler]
    end

    subgraph Business Layer
        Service[ProductService]
    end

    subgraph Data Layer
        Repository[ProductRepository]
        Entity[Product Entity]
    end

    subgraph Database Layer
        MySQL[(MySQL Database)]
    end

    Postman <--> Controller
    Swagger <--> Controller
    Controller <--> Service
    Service <--> Repository
    Repository <--> MySQL
    
    %% Exception Flow
    Controller -- Validation Fails --> ExceptionHandler
    Service -- Resource Not Found --> ExceptionHandler
    ExceptionHandler -- JSON Error Response --> Client Layer
```

## Component Breakdown

### 1. Controller Layer
Handles incoming HTTP requests and returns HTTP responses. It uses Spring MVC annotations like `@RestController`, `@GetMapping`, `@PostMapping`, etc. It also triggers validation using the `@Valid` annotation.

### 2. Service Layer
Contains the core business logic. It acts as an intermediary between the Controller and the Repository. It handles custom exceptions when business rules are violated (e.g., resource not found).

### 3. Repository Layer
Uses Spring Data JPA to interact with the MySQL database. It provides out-of-the-box CRUD operations by extending `JpaRepository`.

### 4. Exception Handling Layer
A cross-cutting concern implemented using `@ControllerAdvice`. It intercepts exceptions thrown across all layers and transforms them into structured JSON error responses.

### 5. Validation Layer
Utilizes Jakarta Bean Validation annotations (`@NotBlank`, `@Positive`, etc.) directly on the Entity fields. This ensures that only valid data enters the system.
