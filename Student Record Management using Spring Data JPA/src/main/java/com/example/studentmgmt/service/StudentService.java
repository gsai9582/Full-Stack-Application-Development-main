package com.example.studentmgmt.service;

import com.example.studentmgmt.dto.StudentDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface StudentService {
    StudentDTO createStudent(StudentDTO studentDTO);
    List<StudentDTO> getAllStudents();
    StudentDTO getStudentById(Long id);
    StudentDTO updateStudent(Long id, StudentDTO studentDTO);
    void deleteStudent(Long id);
    
    // Filtering
    List<StudentDTO> getStudentsByDepartment(String department);
    List<StudentDTO> getStudentsByAgeRange(Integer minAge, Integer maxAge);
    List<StudentDTO> getHighAchievers(Double minGpa);
    
    // Pagination and Sorting
    Page<StudentDTO> getPaginatedStudents(Pageable pageable);
}
