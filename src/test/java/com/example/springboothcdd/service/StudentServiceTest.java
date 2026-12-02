package com.example.springboothcdd.service;

import com.example.springboothcdd.model.Student;
import com.example.springboothcdd.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentServiceImpl studentService;

    @Test
    void getAllStudentsReturnsExpectedListSize() {
        Student firstStudent = createStudent(1L, "Alice Johnson", "alice@example.com");
        Student secondStudent = createStudent(2L, "Brian Smith", "brian@example.com");
        Student thirdStudent = createStudent(3L, "Carla Williams", "carla@example.com");
        when(studentRepository.findAll()).thenReturn(
                List.of(firstStudent, secondStudent, thirdStudent)
        );

        List<Student> students = studentService.getAllStudents();

        assertEquals(3, students.size());
        verify(studentRepository).findAll();
    }

    @Test
    void getStudentByIdReturnsExpectedStudentData() {
        Long studentId = 42L;
        Student expectedStudent = createStudent(
                studentId,
                "Dana Thompson",
                "dana@example.com"
        );
        when(studentRepository.findById(studentId)).thenReturn(Optional.of(expectedStudent));

        Student student = studentService.getStudentById(studentId);

        assertAll(
                () -> assertEquals(studentId, student.getId()),
                () -> assertEquals("Dana Thompson", student.getStudentName()),
                () -> assertEquals("dana@example.com", student.getEmail())
        );
        verify(studentRepository).findById(studentId);
    }

    @Test
    void saveStudentSavesStudentExactlyOnce() {
        Student student = createStudent(4L, "Evan Brooks", "evan@example.com");

        studentService.saveStudent(student);

        verify(studentRepository, times(1)).save(student);
    }

    private Student createStudent(Long id, String name, String email) {
        Student student = new Student();
        student.setId(id);
        student.setStudentName(name);
        student.setEmail(email);
        return student;
    }
}
