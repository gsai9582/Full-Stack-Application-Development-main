package com.example.studentmgmt.repository;

import com.example.studentmgmt.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Derived Query Methods
    List<Student> findByDepartment(String department);

    List<Student> findByAgeGreaterThan(Integer age);

    List<Student> findByDepartmentAndAge(String department, Integer age);

    // Custom JPQL Query
    @Query("SELECT s FROM Student s WHERE s.gpa >= :minGpa")
    List<Student> findHighAchievers(@Param("minGpa") Double minGpa);

    // Native SQL Query
    @Query(value = "SELECT * FROM students WHERE email LIKE %:domain", nativeQuery = true)
    List<Student> findByEmailDomain(@Param("domain") String domain);
    
    // Search by name containing (ignore case)
    List<Student> findByNameContainingIgnoreCase(String name);
}
