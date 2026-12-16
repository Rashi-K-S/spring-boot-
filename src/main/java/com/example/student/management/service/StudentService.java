
package com.example.student.management.service;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import com.example.student.management.dto.StudentDTO;
import com.example.student.management.exception.StudentNotFoundException;
import com.example.student.management.model.Student;
import com.example.student.management.repository.StudentRepository;
import org.springframework.transaction.annotation.Transactional;
@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private static final Logger logger =
        LoggerFactory.getLogger(StudentService.class);
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }


 @Transactional
 public Student updateStudent(int id, StudentDTO updatedDTO) {

    Student student = studentRepository.findById(id)
            .orElseThrow(() ->
                new StudentNotFoundException("Student not found"));

    student.setName(updatedDTO.getName());
    student.setAge(updatedDTO.getAge());
    student.setDepartment(updatedDTO.getDepartment());

    return studentRepository.save(student);
}

    // Delete a student
 @Transactional
 public void deleteStudent(int id) {

    Student student = studentRepository.findById(id)
            .orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));

    studentRepository.delete(student);
}
public Student addStudent(StudentDTO studentDTO) {

    Student student = new Student();

    student.setName(studentDTO.getName());
    student.setAge(studentDTO.getAge());
    student.setDepartment(studentDTO.getDepartment());

    return studentRepository.save(student);
}
public List<StudentDTO> getAllStudentsDTO() {

    logger.info("Fetching all students");

    List<Student> students = studentRepository.findAll();

    logger.info("Total students found: {}", students.size());

    // Keep your existing DTO conversion logic here
    List<StudentDTO> studentDTOs = new ArrayList<>();

    for (Student student : students) {

        StudentDTO dto = new StudentDTO(
                student.getName(),
                student.getAge(),
                student.getDepartment()
        );

        studentDTOs.add(dto);
    }

    return studentDTOs;
}

public List<StudentDTO> getStudentsByDepartment(String department) {

    List<Student> students =
            studentRepository.findByDepartment(department);

    List<StudentDTO> studentDTOs = new ArrayList<>();

    for (Student student : students) {

        StudentDTO dto = new StudentDTO(
                student.getName(),
                student.getAge(),
                student.getDepartment()
        );

        studentDTOs.add(dto);
    }

    return studentDTOs;
}
}
