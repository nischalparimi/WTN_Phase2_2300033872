package com.wipro.studentapi.service;

import com.wipro.studentapi.model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class StudentServiceTest {
    private StudentService studentService;

    @BeforeEach
    void setUp() { studentService = new StudentService(); }

    @Test
    void returnsInitialStudents() {
        List<Student> students = studentService.findAll();
        assertEquals(2, students.size());
        assertEquals("Asha Rao", students.get(0).getStudentName());
    }

    @Test
    void createsAndFindsStudent() {
        Student created = studentService.save(new Student(null, "Meera Shah", "Computer Science", "meera@example.com", 91));
        assertEquals(3L, created.getStudentId());
        assertEquals("Meera Shah", studentService.findById(created.getStudentId()).orElseThrow().getStudentName());
    }

    @Test
    void deletesExistingStudentAndReportsMissingStudent() {
        assertTrue(studentService.deleteById(1L));
        assertFalse(studentService.deleteById(1L));
        assertTrue(studentService.findById(1L).isEmpty());
    }
}
