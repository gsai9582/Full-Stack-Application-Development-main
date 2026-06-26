# Student Data Management System

A robust Student Management System built with **Spring Boot**, **Spring Data JPA**, and **MySQL**. This project demonstrates industry-standard practices for building RESTful APIs with advanced data access features like pagination, sorting, and custom queries.

## 🚀 Features
- **Full CRUD Operations**: Create, Read, Update, and Delete student records.
- **Advanced Searching**: Filter students by department, age range, and GPA.
- **Pagination & Sorting**: Efficiently handle large datasets using `Pageable` and `Sort`.
- **Custom Queries**: Implementation of Derived Queries, JPQL, and Native SQL.
- **Robust Exception Handling**: Global exception handler for consistent error responses.
- **Validation**: Data integrity enforced via Hibernate Validator.
- **Swagger Documentation**: Interactive API testing interface.

## 🛠️ Technical Stack
- **Backend**: Java 17, Spring Boot 3.2.5
- **Data Access**: Spring Data JPA, Hibernate
- **Database**: MySQL 8.0
- **API Documentation**: Springdoc OpenAPI (Swagger UI)
- **Build Tool**: Maven

## 🏗️ Project Architecture
The project follows a standard 3-tier architecture:
1. **Controller Layer**: Handles HTTP requests and returns DTOs.
2. **Service Layer**: Contains business logic and orchestrates data flow.
3. **Repository Layer**: Interfaces with MySQL using Spring Data JPA.

```mermaid
graph TD
    Client[Postman / Browser] -->|HTTP Request| Controller[StudentController]
    Controller -->|DTO| Service[StudentService]
    Service -->|Entity| Repository[StudentRepository]
    Repository -->|SQL| Database[(MySQL DB)]
```

## 📋 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/students` | Create a new student |
| GET | `/api/students` | Get all students |
| GET | `/api/students/{id}` | Get student by ID |
| PUT | `/api/students/{id}` | Update student details |
| DELETE | `/api/students/{id}` | Delete a student |
| GET | `/api/students/search/department?dept=CS` | Search by department |
| GET | `/api/students/page?page=0&size=5&sort=gpa,desc` | Paginated & Sorted list |

## 🛠️ Setup Instructions
1. **Database Setup**:
   - Create a database named `student_db` in MySQL.
   - Update `src/main/resources/application.properties` with your MySQL username and password.
2. **Run Application**:
   - Run `mvn spring-boot:run` or start `StudentMgmtApplication.java` from your IDE.
3. **Test APIs**:
   - Access Swagger UI: `http://localhost:8080/swagger-ui.html`

## 📊 Sample JSON Request
```json
{
  "name": "John Doe",
  "age": 21,
  "department": "Computer Science",
  "email": "john.doe@example.com",
  "gpa": 3.8
}
```
