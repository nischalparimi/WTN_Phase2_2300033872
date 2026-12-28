package com.wipro.validationapi.service;

import com.wipro.validationapi.exception.DuplicateStudentException;
import com.wipro.validationapi.exception.InvalidMarksException;
import com.wipro.validationapi.exception.StudentNotFoundException;
import com.wipro.validationapi.model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StudentServiceTest {
    private StudentService studentService;
    @BeforeEach void setUp() { studentService = new StudentService(); }
    @Test void createsValidStudent() {
        Student student = studentService.create(new Student(null, "Meera Shah", "CS", "meera@example.com", 90));
        assertEquals(3L, student.getStudentId());
    }
    @Test void rejectsDuplicateEmail() {
        assertThrows(DuplicateStudentException.class,
                () -> studentService.create(new Student(null, "Another Asha", "IT", "ASHA@example.com", 80)));
    }
    @Test void rejectsMarksOutsideRange() {
        assertThrows(InvalidMarksException.class,
                () -> studentService.create(new Student(null, "Meera Shah", "CS", "meera@example.com", 101)));
    }
    @Test void throwsNotFoundForMissingStudent() {
        assertThrows(StudentNotFoundException.class, () -> studentService.findById(999L));
    }
}
