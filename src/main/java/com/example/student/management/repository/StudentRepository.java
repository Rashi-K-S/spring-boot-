package com.example.student.management.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

import com.example.student.management.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
  List<Student> findByDepartment(String department);
}