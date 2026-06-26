package com.example.studentmgmt.service.impl;

import com.example.studentmgmt.dto.StudentDTO;
import com.example.studentmgmt.entity.Student;
import com.example.studentmgmt.exception.ResourceNotFoundException;
import com.example.studentmgmt.repository.StudentRepository;
import com.example.studentmgmt.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    @Override
    public StudentDTO createStudent(StudentDTO studentDTO) {
        Student student = mapToEntity(studentDTO);
        Student savedStudent = studentRepository.save(student);
        return mapToDTO(savedStudent);
    }

    @Override
    public List<StudentDTO> getAllStudents() {
        return studentRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public StudentDTO getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
        return mapToDTO(student);
    }

    @Override
    public StudentDTO updateStudent(Long id, StudentDTO studentDTO) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
        
        student.setName(studentDTO.getName());
        student.setAge(studentDTO.getAge());
        student.setDepartment(studentDTO.getDepartment());
        student.setEmail(studentDTO.getEmail());
        student.setGpa(studentDTO.getGpa());
        
        Student updatedStudent = studentRepository.save(student);
        return mapToDTO(updatedStudent);
    }

    @Override
    public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
        studentRepository.delete(student);
    }

    @Override
    public List<StudentDTO> getStudentsByDepartment(String department) {
        return studentRepository.findByDepartment(department).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<StudentDTO> getStudentsByAgeRange(Integer minAge, Integer maxAge) {
        // We can use a derived query or filter manually. Let's use repository if we add it.
        // For now, let's use the ageGreaterThan we added and filter further if needed, 
        // or just add findByAgeBetween to repository.
        // Let's assume we use findByAgeGreaterThan for demonstration.
        return studentRepository.findByAgeGreaterThan(minAge).stream()
                .filter(s -> s.getAge() <= maxAge)
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<StudentDTO> getHighAchievers(Double minGpa) {
        return studentRepository.findHighAchievers(minGpa).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Page<StudentDTO> getPaginatedStudents(Pageable pageable) {
        return studentRepository.findAll(pageable)
                .map(this::mapToDTO);
    }

    // Helper Methods for Mapping
    private StudentDTO mapToDTO(Student student) {
        StudentDTO dto = new StudentDTO();
        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setAge(student.getAge());
        dto.setDepartment(student.getDepartment());
        dto.setEmail(student.getEmail());
        dto.setGpa(student.getGpa());
        return dto;
    }

    private Student mapToEntity(StudentDTO dto) {
        return Student.builder()
                .name(dto.getName())
                .age(dto.getAge())
                .department(dto.getDepartment())
                .email(dto.getEmail())
                .gpa(dto.getGpa())
                .build();
    }
}
