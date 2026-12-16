
package com.example.student.management.service;

import com.example.student.management.dto.StudentDTO;
import com.example.student.management.model.Student;
import com.example.student.management.repository.StudentRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    @Test
    void addStudentTest() {

        // Input received from the user
        StudentDTO dto = new StudentDTO(
            "Rahul", 21, "CSE"
        );

        // Mock repository save operation
        when(studentRepository.save(any(Student.class)))
            .thenAnswer(invocation -> invocation.getArgument(0));

        // Call the actual service method
        Student result = studentService.addStudent(dto);

        // Verify the result
        assertEquals("Rahul", result.getName());
        assertEquals(21, result.getAge());
        assertEquals("CSE", result.getDepartment());

        // Verify repository save was called
        verify(studentRepository, times(1))
            .save(any(Student.class));
    }
}
