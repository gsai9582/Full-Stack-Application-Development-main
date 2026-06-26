# VibeCloud AI: Inventory Management Service

VibeCloud AI is a cloud-native Inventory Management Service developed using **Vibe Coding** and **Iterative Prompt Engineering**. It demonstrates a step-by-step evolution from a basic REST API to a production-ready, secured, and automated cloud application.

## Core Features
- **REST APIs:** Full CRUD operations for Inventory Management.
- **Security:** JWT Authentication and Role-based Access Control (Spring Security).
- **Validation:** Robust data integrity checks and Global Exception Handling.
- **Cloud Ready:** Multi-stage Docker build and Kubernetes orchestration.
- **Automation:** CI/CD via GitHub Actions and Infrastructure as Code (Terraform).

## Tech Stack
- **Backend:** Spring Boot 3, Java 17, Maven.
- **Database:** MySQL.
- **Security:** Spring Security, JWT, BCrypt.
- **DevOps:** Docker, Kubernetes, Terraform, GitHub Actions.

## Project Structure
```text
.
├── .github/workflows/   # CI/CD pipeline
├── docs/                # Architecture and Workflow diagrams
├── k8s/                 # Kubernetes manifests
├── reports/             # Prompt evolution and comparison analysis
├── src/                 # Java source code
├── terraform/           # AWS infrastructure templates
├── Dockerfile           # Docker configuration
├── docker-compose.yml   # Local environment setup
└── pom.xml              # Maven dependencies
```

## Setup & Execution

### 1. Local Development (Docker Compose)
To run the application and MySQL locally:
```bash
docker-compose up --build
```
The API will be available at `http://localhost:8080`.

### 2. Manual Maven Execution
Ensure MySQL is running and update `application.properties`, then:
```bash
mvn clean install
mvn spring-boot:run
```

### 3. API Endpoints
- **Authentication:**
    - `POST /api/auth/register`: Register a new user.
    - `POST /api/auth/login`: Login and receive JWT token.
- **Products (Requires JWT):**
    - `GET /api/products`: List all products.
    - `POST /api/products`: Create a new product.
    - `PUT /api/products/{id}`: Update an existing product.
    - `DELETE /api/products/{id}`: Remove a product.

## Reports & Documentation
- [Prompt Evolution Report](reports/PROMPT_EVOLUTION.md)
- [Comparison Analysis](reports/COMPARISON_ANALYSIS.md)
- [Architecture Diagrams](docs/ARCHITECTURE.md)

## Author
Developed as part of the Full Stack Application Development (FSAD) Tasks.
