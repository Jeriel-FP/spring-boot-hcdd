package com.example.springboothcdd.service;

import com.example.springboothcdd.model.Student;
import org.springframework.data.domain.Page;

import java.util.List;

public interface StudentService {

    List<Student> getAllStudents();

    void saveStudent(Student student);

    Student getStudentById(Long id);

    void deleteStudentById(Long id);

    Page<Student> findPaginated(int pageNo, int pageSize, String sortField, String sortDirection);
}
