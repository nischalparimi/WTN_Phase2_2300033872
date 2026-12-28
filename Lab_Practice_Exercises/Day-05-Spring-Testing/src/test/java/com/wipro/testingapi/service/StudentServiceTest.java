package com.wipro.testingapi.service;

import com.wipro.testingapi.model.Student;
import com.wipro.testingapi.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {
    @Mock private StudentRepository studentRepository;
    @InjectMocks private StudentService studentService;

    @Test void returnsAllStudents() {
        when(studentRepository.findAll()).thenReturn(List.of(new Student(1L, "Asha Rao", "CS", "asha@example.com", 88)));
        assertEquals(1, studentService.findAll().size());
        verify(studentRepository).findAll();
    }
    @Test void createsStudent() {
        Student input = new Student(null, "Meera Shah", "CS", "meera@example.com", 91);
        when(studentRepository.save(input)).thenReturn(new Student(3L, "Meera Shah", "CS", "meera@example.com", 91));
        assertEquals(3L, studentService.create(input).getStudentId());
        verify(studentRepository).save(input);
    }
    @Test void retrievesStudentById() {
        Student expected = new Student(1L, "Asha Rao", "CS", "asha@example.com", 88);
        when(studentRepository.findById(1L)).thenReturn(Optional.of(expected));
        assertSame(expected, studentService.findById(1L));
        verify(studentRepository).findById(1L);
    }
    @Test void throwsWhenStudentIsMissing() {
        when(studentRepository.findById(999L)).thenReturn(Optional.empty());
        assertThrows(StudentNotFoundException.class, () -> studentService.findById(999L));
    }
    @Test void deletesExistingStudent() {
        when(studentRepository.existsById(1L)).thenReturn(true);
        studentService.delete(1L);
        verify(studentRepository).deleteById(1L);
    }
}
