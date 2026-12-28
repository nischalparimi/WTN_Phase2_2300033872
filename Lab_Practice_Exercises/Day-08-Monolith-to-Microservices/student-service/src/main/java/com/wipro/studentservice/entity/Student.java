package com.wipro.studentservice.entity;
import jakarta.persistence.*;
@Entity @Table(name="students") public class Student {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long studentId;
 private String studentName; private String email; private String department;
 public Student() {} public Student(String studentName,String email,String department){this.studentName=studentName;this.email=email;this.department=department;}
 public Long getStudentId(){return studentId;} public String getStudentName(){return studentName;} public String getEmail(){return email;} public String getDepartment(){return department;}
 public void setStudentId(Long id){studentId=id;} public void setStudentName(String value){studentName=value;} public void setEmail(String value){email=value;} public void setDepartment(String value){department=value;}
}
