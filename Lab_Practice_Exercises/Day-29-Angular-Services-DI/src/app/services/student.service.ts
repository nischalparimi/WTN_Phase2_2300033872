import { Injectable } from '@angular/core';
import { StudentDraft, StudentRecord } from './student.model';

@Injectable({ providedIn: 'root' })
export class StudentService {
  private students: StudentRecord[] = [
    { id: 401, name: 'Asha Rao', department: 'Computer Science', email: 'asha@example.com' },
    { id: 402, name: 'Rahul Sen', department: 'Information Technology', email: 'rahul@example.com' },
    { id: 403, name: 'Meera Das', department: 'Electronics', email: 'meera@example.com' }
  ];

  getStudents(): StudentRecord[] { return this.students.map(student => ({ ...student })); }
  getStudentById(id: number): StudentRecord | undefined {
    const student = this.students.find(item => item.id === id);
    return student ? { ...student } : undefined;
  }
  addStudent(draft: StudentDraft): StudentRecord {
    const student = { ...draft, id: Math.max(400, ...this.students.map(item => item.id)) + 1 };
    this.students = [...this.students, student];
    return { ...student };
  }
  updateStudent(id: number, draft: StudentDraft): boolean {
    const index = this.students.findIndex(student => student.id === id);
    if (index < 0) return false;
    this.students = this.students.map(student => student.id === id ? { ...draft, id } : student);
    return true;
  }
  deleteStudent(id: number): boolean {
    if (!this.students.some(student => student.id === id)) return false;
    this.students = this.students.filter(student => student.id !== id);
    return true;
  }
}
