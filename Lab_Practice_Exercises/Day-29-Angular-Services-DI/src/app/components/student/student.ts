import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { StudentDraft, StudentRecord } from '../../services/student.model';
import { StudentService } from '../../services/student.service';

@Component({ selector: 'app-student', imports: [FormsModule], templateUrl: './student.html', styleUrl: './student.css' })
export class Student {
  private readonly studentService = inject(StudentService);
  students = this.studentService.getStudents();
  search = '';
  editingId: number | null = null;
  form: StudentDraft = this.emptyDraft();
  message = '';

  get filteredStudents(): StudentRecord[] {
    const query = this.search.trim().toLowerCase();
    return this.students.filter(student => `${student.name} ${student.department} ${student.email}`.toLowerCase().includes(query));
  }
  edit(student: StudentRecord): void {
    this.editingId = student.id;
    this.form = { name: student.name, department: student.department, email: student.email };
    this.message = `Editing ${student.name}`;
  }
  save(): void {
    if (this.editingId === null) {
      const added = this.studentService.addStudent(this.form);
      this.message = `Added ${added.name} (ID ${added.id})`;
    } else {
      this.studentService.updateStudent(this.editingId, this.form);
      this.message = `Updated ${this.form.name}`;
    }
    this.refresh();
    this.cancel();
  }
  remove(student: StudentRecord): void {
    this.studentService.deleteStudent(student.id);
    this.message = `Deleted ${student.name}`;
    this.refresh();
  }
  cancel(): void { this.editingId = null; this.form = this.emptyDraft(); }
  private refresh(): void { this.students = this.studentService.getStudents(); }
  private emptyDraft(): StudentDraft { return { name: '', department: '', email: '' }; }
}
