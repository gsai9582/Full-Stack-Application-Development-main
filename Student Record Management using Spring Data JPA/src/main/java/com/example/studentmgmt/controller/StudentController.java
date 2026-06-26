package com.example.studentmgmt.controller;

import com.example.studentmgmt.dto.StudentDTO;
import com.example.studentmgmt.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class StudentController {

    private final StudentService studentService;

    // Create Student
    @PostMapping
    public ResponseEntity<StudentDTO> createStudent(@Valid @RequestBody StudentDTO studentDTO) {
        return new ResponseEntity<>(studentService.createStudent(studentDTO), HttpStatus.CREATED);
    }

    // Get All Students
    @GetMapping
    public ResponseEntity<List<StudentDTO>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    // Get Student by ID
    @GetMapping("/{id}")
    public ResponseEntity<StudentDTO> getStudentById(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    // Update Student
    @PutMapping("/{id}")
    public ResponseEntity<StudentDTO> updateStudent(@PathVariable Long id, @Valid @RequestBody StudentDTO studentDTO) {
        return ResponseEntity.ok(studentService.updateStudent(id, studentDTO));
    }

    // Delete Student
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok("Student deleted successfully");
    }

    // Search by Department
    @GetMapping("/search/department")
    public ResponseEntity<List<StudentDTO>> getStudentsByDepartment(@RequestParam String dept) {
        return ResponseEntity.ok(studentService.getStudentsByDepartment(dept));
    }

    // Search by Age Range
    @GetMapping("/search/age")
    public ResponseEntity<List<StudentDTO>> getStudentsByAgeRange(
            @RequestParam Integer min, @RequestParam Integer max) {
        return ResponseEntity.ok(studentService.getStudentsByAgeRange(min, max));
    }

    // Custom JPQL Query: High Achievers
    @GetMapping("/high-achievers")
    public ResponseEntity<List<StudentDTO>> getHighAchievers(@RequestParam Double minGpa) {
        return ResponseEntity.ok(studentService.getHighAchievers(minGpa));
    }

    // Pagination and Sorting
    // Example URL: /api/students/page?page=0&size=5&sort=name,desc
    @GetMapping("/page")
    public ResponseEntity<Page<StudentDTO>> getPaginatedStudents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {
        
        Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return ResponseEntity.ok(studentService.getPaginatedStudents(pageable));
    }
}
