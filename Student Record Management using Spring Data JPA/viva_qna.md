# Viva Questions & Answers - Spring Data JPA

### 1. What is Spring Data JPA?
**Answer**: Spring Data JPA is part of the larger Spring Data family that makes it easy to implement JPA-based repositories. It reduces the amount of boilerplate code required to implement data access layers by providing a set of interfaces like `JpaRepository` that provide CRUD and pagination out of the box.

### 2. What is the difference between JPQL and Native Query?
**Answer**:
- **JPQL (Java Persistence Query Language)**: It is an object-oriented query language that focuses on entities and their properties rather than database tables. It is database-independent.
- **Native Query**: It is a standard SQL query that targets specific database tables and columns. It is database-dependent but useful for complex operations that JPQL cannot handle.

### 3. What are the advantages of using Spring Data JPA?
**Answer**:
- **Less Boilerplate**: No need to write DAO implementation classes.
- **Derived Queries**: Automatically generates queries based on method names (e.g., `findByDepartment`).
- **Pagination and Sorting**: Built-in support using `Pageable` and `Sort`.
- **Transaction Management**: Seamless integration with `@Transactional`.

### 4. What is the benefit of Pagination and Sorting?
**Answer**:
- **Performance**: Instead of loading 10,000 records into memory, we load only a specific page (e.g., 20 records), reducing memory consumption and improving response time.
- **User Experience**: Users can easily navigate through data in chunks and organize it as per their preference (e.g., highest GPA first).

### 5. What does `@Entity` and `@Table` do?
**Answer**:
- `@Entity`: Marks the class as a JPA entity, meaning it will be mapped to a database table.
- `@Table`: Specifies the name of the database table to which this entity is mapped (optional if the class name is the same as the table name).

### 6. How do you handle exceptions globally in Spring Boot?
**Answer**: By using the `@RestControllerAdvice` annotation on a class and defining methods with `@ExceptionHandler` to catch and handle specific exceptions like `ResourceNotFoundException`.

### 7. What is Hibernate?
**Answer**: Hibernate is an Object-Relational Mapping (ORM) tool for Java. It implements the JPA specification and handles the conversion of Java objects to database records and vice versa.

### 8. What is the purpose of `application.properties`?
**Answer**: It is used to configure application-level settings such as database connection strings, server ports, logging levels, and Hibernate properties like `ddl-auto`.
