import { ChangeDetectorRef, Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { StudentApiService } from '../../services/student-api.service';
import { StudentDraft } from '../../services/student.model';

@Component({ selector: 'app-add-student-page', imports: [FormsModule, RouterLink], template: `<section class="panel form-panel"><a routerLink="/students">← All students</a><p class="eyebrow">POST /students</p><h1>Register a student</h1><form #studentForm="ngForm" (ngSubmit)="save()"><label>Name<input name="studentName" required [(ngModel)]="form.studentName" /></label><label>Department<input name="department" required [(ngModel)]="form.department" /></label><label>Email<input name="email" required email [(ngModel)]="form.email" /></label><label>Marks<input name="marks" required type="number" min="0" max="100" [(ngModel)]="form.marks" /></label>@if (error) { <p class="error" role="alert">{{ error }}</p> }<button type="submit" [disabled]="studentForm.invalid || saving">{{ saving ? 'Saving…' : 'Register' }}</button></form></section>` })
export class AddStudentPage {
  private readonly api = inject(StudentApiService);
  private readonly router = inject(Router);
  private readonly cdr = inject(ChangeDetectorRef);
  form: StudentDraft = { studentName: '', department: '', email: '', marks: 0 };
  saving = false;
  error = '';
  save(): void {
    this.saving = true; this.error = '';
    this.api.addStudent(this.form).subscribe({
      next: student => void this.router.navigate(['/students', student.studentId]),
      error: error => { this.error = `Registration failed (${error.status || 'network error'}).`; this.saving = false; this.cdr.markForCheck(); }
    });
  }
}
