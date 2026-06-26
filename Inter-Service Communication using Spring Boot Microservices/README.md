# Microservices Inter-Service Communication Demo

This project demonstrates a complete microservices architecture using Spring Boot and Spring Cloud. It features service discovery, API gateway routing, inter-service communication via OpenFeign, and fault tolerance with Resilience4j.

## Architecture Diagram

```mermaid
graph TD
    Client[Postman / Browser] -->|Port 9000| Gateway[API Gateway]
    Gateway -->|/product/**| ProductService[Product Service :8081]
    Gateway -->|/order/**| OrderService[Order Service :8082]
    
    OrderService -->|OpenFeign| ProductService
    
    ProductService -.->|Register| Eureka[Eureka Server :8761]
    OrderService -.->|Register| Eureka
    Gateway -.->|Register| Eureka
    
    subgraph Service Layer
        ProductService
        OrderService
    end
    
    subgraph Discovery
        Eureka
    end
```

## Technology Stack
- **Backend**: Spring Boot 3.2.5
- **Spring Cloud**: 2023.0.1
- **Discovery**: Netflix Eureka
- **Gateway**: Spring Cloud Gateway
- **Communication**: OpenFeign
- **Fault Tolerance**: Resilience4j (Circuit Breaker)
- **Database**: H2 (In-memory)
- **Build Tool**: Maven

## Project Components

1.  **Eureka Server (Port 8761)**: The service registry where all microservices register themselves.
2.  **Product Service (Port 8081)**: Manages product information.
3.  **Order Service (Port 8082)**: Manages orders. It calls the Product Service to get product details before saving an order.
4.  **API Gateway (Port 8080)**: Central entry point. Routes `/product/**` to Product Service and `/order/**` to Order Service.

## Setup and Running

### Prerequisites
- Java 17 or higher
- Maven installed

### Step-by-Step Execution
1.  **Start Eureka Server**:
    ```bash
    cd eureka-server
    mvn spring-boot:run
    ```
    Verify at `http://localhost:8761`.

2.  **Start Product Service**:
    ```bash
    cd product-service
    mvn spring-boot:run
    ```

3.  **Start Order Service**:
    ```bash
    cd order-service
    mvn spring-boot:run
    ```

4.  **Start API Gateway**:
    ```bash
    cd api-gateway
    mvn spring-boot:run
    ```

## API Endpoints (via Gateway)

### Product Service
- **Add Product**: `POST http://localhost:8080/product/api/products`
  ```json
  {
    "name": "Laptop",
    "price": 1200.0,
    "quantity": 10
  }
  ```
- **Get All Products**: `GET http://localhost:8080/product/api/products`
- **Get Product by ID**: `GET http://localhost:8080/product/api/products/1`

### Order Service
- **Place Order**: `POST http://localhost:8080/order/api/orders/{productId}/{quantity}`
  - Example: `POST http://localhost:8080/order/api/orders/1/2`
- **Get All Orders**: `GET http://localhost:8080/order/api/orders`

## Fault Tolerance (Circuit Breaker)
If the **Product Service** is down, the **Order Service** will trigger a fallback method.
- Instead of throwing a 500 error, it will return an Order object with `totalPrice: 0.0` and log a fallback message.
- This prevents cascading failures in the distributed system.
