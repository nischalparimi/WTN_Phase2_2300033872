package com.wipro.studentjpa.repository;

import com.wipro.studentjpa.entity.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class StudentRepositoryTest {
    @Autowired private StudentRepository studentRepository;

    @BeforeEach
    void addStudents() {
        studentRepository.deleteAll();
        studentRepository.saveAll(List.of(
                new Student("Asha Rao", "Computer Science", "asha@example.com", 88),
                new Student("Rahul Das", "Information Technology", "rahul@example.com", 76),
                new Student("Asha Menon", "Computer Science", "asha.menon@example.com", 95)));
    }

    @Test
    void savesListsFindsAndDeletesStudents() {
        List<Student> students = studentRepository.findAll();
        assertEquals(3, students.size());
        Student saved = studentRepository.save(new Student("Meera Shah", "Electronics", "meera@example.com", 91));
        assertTrue(studentRepository.findById(saved.getStudentId()).isPresent());
        studentRepository.deleteById(saved.getStudentId());
        assertFalse(studentRepository.findById(saved.getStudentId()).isPresent());
    }

    @Test
    void findsByDepartment() {
        assertEquals(2, studentRepository.findByDepartment("Computer Science").size());
    }

    @Test
    void findsByExactStudentName() {
        assertEquals(1, studentRepository.findByStudentName("Rahul Das").size());
    }

    @Test
    void findsStudentsWithMarksAboveThreshold() {
        List<Student> highScorers = studentRepository.findByMarksGreaterThan(80);
        assertEquals(2, highScorers.size());
    }
}

