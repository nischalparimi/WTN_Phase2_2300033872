package com.wipro.openapi.model;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "Student", description = "A student enrolled in a department")
public class Student {
    @Schema(description = "Unique student ID", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long studentId;
    @Schema(description = "Student's full name", example = "Asha Rao", requiredMode = Schema.RequiredMode.REQUIRED)
    private String studentName;
    @Schema(description = "Academic department", example = "Computer Science", requiredMode = Schema.RequiredMode.REQUIRED)
    private String department;
    @Schema(description = "Student email", example = "asha@example.com", requiredMode = Schema.RequiredMode.REQUIRED)
    private String email;
    @Schema(description = "Marks from 0 through 100", example = "88", minimum = "0", maximum = "100")
    private int marks;
    public Student() { }
    public Student(Long studentId, String studentName, String department, String email, int marks) {
        this.studentId = studentId; this.studentName = studentName; this.department = department;
        this.email = email; this.marks = marks;
    }
    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public int getMarks() { return marks; }
    public void setMarks(int marks) { this.marks = marks; }
}
