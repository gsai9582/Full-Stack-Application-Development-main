# System Architecture & Workflow

## High-Level Architecture
```mermaid
graph TD
    User([User/Client]) -->|REST Request| Gateway[API Gateway / Load Balancer]
    Gateway -->|JWT Auth| App[Spring Boot Inventory Service]
    App -->|JPA/SQL| DB[(MySQL Database)]
    
    subgraph Cloud Infrastructure (AWS)
        EC2[EC2 Instance/EKS]
        VPC[VPC/Security Groups]
    end
    
    App -.-> EC2
    DB -.-> VPC
```

## Prompt Engineering Lifecycle
```mermaid
flowchart LR
    P1[v1: Basic API] --> P2[v2: Structure & Validation]
    P2 --> P3[v3: Cloud & Docker]
    P3 --> P4[v4: Security & Production]
    P4 --> Final[Production Ready Feature]
```

## CI/CD Workflow
```mermaid
sequenceDiagram
    participant Dev as Developer
    participant GH as GitHub Actions
    participant DH as Docker Hub
    participant Cloud as Cloud Provider (AWS)
    
    Dev->>GH: Git Push
    GH->>GH: Run Maven Build & Tests
    GH->>GH: Build Docker Image
    GH->>DH: Push Image
    GH->>Cloud: Trigger Deployment (Terraform)
```

## Security Flow (JWT)
```mermaid
sequenceDiagram
    participant Client
    participant Auth as Auth Controller
    participant JWT as JWT Provider
    participant Resource as Product API
    
    Client->>Auth: Login(username, password)
    Auth->>JWT: Generate Token
    JWT-->>Client: JWT Token
    Client->>Resource: GET /products (Header: Bearer JWT)
    Resource->>JWT: Validate Token
    JWT-->>Resource: Token Valid
    Resource-->>Client: Product Data
```
