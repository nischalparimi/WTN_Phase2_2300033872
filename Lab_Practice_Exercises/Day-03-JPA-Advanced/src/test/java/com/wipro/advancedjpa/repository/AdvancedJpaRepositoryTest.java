package com.wipro.advancedjpa.repository;

import com.wipro.advancedjpa.entity.Address;
import com.wipro.advancedjpa.entity.Course;
import com.wipro.advancedjpa.entity.Department;
import com.wipro.advancedjpa.entity.Student;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class AdvancedJpaRepositoryTest {
    @Autowired private StudentRepository studentRepository;
    @Autowired private DepartmentRepository departmentRepository;
    @Autowired private CourseRepository courseRepository;
    @Autowired private EntityManager entityManager;
    private Department computerScience;

    @BeforeEach
    void prepareStudents() {
        studentRepository.deleteAll();
        courseRepository.deleteAll();
        departmentRepository.deleteAll();
        computerScience = departmentRepository.save(new Department("Computer Science"));
        Department informationTechnology = departmentRepository.save(new Department("Information Technology"));
        Course java = courseRepository.save(new Course("Java"));
        Course spring = courseRepository.save(new Course("Spring Boot"));
        Student zara = student("Zara Sen", "zara@example.com", 92, computerScience, "Pune");
        zara.addCourse(java);
        zara.addCourse(spring);
        Student amit = student("Amit Roy", "amit@example.com", 80, computerScience, "Delhi");
        amit.addCourse(java);
        Student ravi = student("Ravi Das", "ravi@example.com", 65, informationTechnology, "Chennai");
        Student hima = student("Hima Rao", "hima@example.com", 90, informationTechnology, "Kochi");
        studentRepository.saveAll(List.of(zara, amit, ravi, hima));
        studentRepository.flush();
        entityManager.clear();
    }

    private Student student(String name, String email, int marks, Department department, String city) {
        Student student = new Student(name, email, marks);
        student.setDepartment(department);
        student.setAddress(new Address("Main Road", city, "10001"));
        return student;
    }

    @Test
    void paginatesAndFiltersByDepartment() {
        Page<Student> firstPage = studentRepository.findAll(PageRequest.of(0, 2, Sort.by("studentName").ascending()));
        assertEquals(2, firstPage.getContent().size());
        assertEquals(4, firstPage.getTotalElements());
        Page<Student> computerSciencePage = studentRepository.findByDepartment_DepartmentName(
                "Computer Science", PageRequest.of(0, 10));
        assertEquals(2, computerSciencePage.getTotalElements());
    }

    @Test
    void sortsByStudentNameAndMarks() {
        List<Student> byName = studentRepository.findAll(Sort.by("studentName").ascending());
        assertEquals("Amit Roy", byName.get(0).getStudentName());
        List<Student> byMarks = studentRepository.findAll(Sort.by("marks").descending());
        assertEquals(92, byMarks.get(0).getMarks());
    }

    @Test
    void returnsStudentsFromCustomJpqlQuery() {
        assertEquals(2, studentRepository.findAtLeastMarks(90).size());
    }

    @Test
    void persistsOneToOneOneToManyAndManyToManyRelationships() {
        Student zara = studentRepository.findAll(Sort.by("studentName")).get(3);
        assertEquals("Pune", zara.getAddress().getCity());
        assertEquals("Computer Science", zara.getDepartment().getDepartmentName());
        assertEquals(2, zara.getCourses().size());
        assertEquals(2, departmentRepository.findByDepartmentName("Computer Science").orElseThrow().getStudents().size());
        assertEquals(2, courseRepository.findByCourseName("Java").orElseThrow().getStudents().size());
    }
}
