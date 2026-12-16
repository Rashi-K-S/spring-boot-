
package com.example.student.management.controller;

import java.util.List;

import com.example.student.management.dto.StudentDTO;
import com.example.student.management.model.Student;
import com.example.student.management.service.StudentService;

import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import jakarta.validation.Valid;

@RestController
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // GET - Retrieve all students
   @GetMapping("/students")
public ResponseEntity<List<StudentDTO>> getAllStudents() {

    return ResponseEntity.ok(studentService.getAllStudentsDTO());
}

    // POST - Add a new student
    @PostMapping("/students")
public ResponseEntity<Student> addstudent(@Valid @RequestBody StudentDTO studentDTO) {

    Student savedStudent = studentService.addStudent(studentDTO);

    return ResponseEntity.status(HttpStatus.CREATED).body(savedStudent);
}

    // PUT - Update an existing student
 @PutMapping("/students/{id}")
public ResponseEntity<Student> updateStudent(
        @PathVariable int id,
        @Valid @RequestBody StudentDTO updatedDTO) {

    Student updatedStudent =
            studentService.updateStudent(id, updatedDTO);

    return ResponseEntity.ok(updatedStudent);
}

    // DELETE - Delete a student
    @DeleteMapping("/students/{id}")
    public ResponseEntity<String> deletestudent(@PathVariable int id) {

    studentService.deleteStudent(id);

    return ResponseEntity.ok("Student deleted successfully");
     }

     @GetMapping("/students/department/{department}")
public ResponseEntity<List<StudentDTO>> getStudentsByDepartment(
        @PathVariable String department) {

    return ResponseEntity.ok(
            studentService.getStudentsByDepartment(department)
    );
}
} 

