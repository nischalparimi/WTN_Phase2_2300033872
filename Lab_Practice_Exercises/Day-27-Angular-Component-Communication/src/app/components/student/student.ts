import { Component } from '@angular/core';
import { StudentCard, StudentRecord } from '../student-card/student-card';

@Component({ selector: 'app-student', imports: [StudentCard], templateUrl: './student.html', styleUrl: './student.css' })
export class Student {
  readonly students: StudentRecord[] = [
    { id: 201, name: 'Asha Rao', department: 'Computer Science', marks: 86 },
    { id: 202, name: 'Rahul Sen', department: 'Information Technology', marks: 73 },
    { id: 203, name: 'Meera Das', department: 'Electronics', marks: 92 }
  ];
  selectedStudent: StudentRecord | null = null;
  selectStudent(student: StudentRecord): void { this.selectedStudent = student; }
}
