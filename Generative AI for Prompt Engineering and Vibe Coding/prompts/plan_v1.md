# Sample Prompt Engineering Plan (v1)

This plan is used by the evaluator as a “what to generate” specification.

## Project: Product Catalog API

### Data model
- Product
  - id: UUID
  - name: string (1..120)
  - price: decimal (>= 0)
  - currency: string (ISO-4217, 3 letters)
  - createdAt: timestamp

### Required endpoints
- POST /api/products
- GET /api/products
- GET /api/products/{id}
- PUT /api/products/{id}
- DELETE /api/products/{id}

### Authentication
- JWT bearer token
- Require auth for write operations (POST/PUT/DELETE)

### Security & quality requirements
- Input validation (length, range, types)
- Consistent error responses (problem+json)
- Avoid leaking stack traces
- Add unit tests for controllers/services
- Document API using OpenAPI-style comments

### Output format
Generate files:
1. Java (Spring Boot) REST controller + service + DTOs + tests
2. OR Python (FastAPI) equivalent
3. Include at least one prompt-justified rationale checklist

