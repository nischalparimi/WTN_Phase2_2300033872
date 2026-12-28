import { CommonModule } from '@angular/common';
import { ChangeDetectorRef, Component, inject } from '@angular/core';
import { FormBuilder, FormsModule, ReactiveFormsModule, Validators } from '@angular/forms';
import { StudentRegistrationService } from '../../services/student-registration.service';
import { RegistrationForm, StudentCreated } from '../../services/registration.model';

const blankForm = (): RegistrationForm => ({ studentName: '', rollNumber: '', email: '', department: '', gender: '', marks: 0 });
@Component({ selector: 'app-student', imports: [CommonModule, FormsModule, ReactiveFormsModule], templateUrl: './student.html', styleUrl: './student.css' })
export class Student {
  private readonly fb = inject(FormBuilder).nonNullable;
  private readonly api = inject(StudentRegistrationService);
  private readonly cdr = inject(ChangeDetectorRef);
  templateModel = blankForm();
  readonly reactiveForm = this.fb.group({
    studentName: ['', [Validators.required, Validators.minLength(3)]],
    rollNumber: ['', [Validators.required, Validators.pattern(/^[A-Za-z0-9-]{4,12}$/)]],
    email: ['', [Validators.required, Validators.email]],
    department: ['', Validators.required],
    gender: ['', Validators.required],
    marks: [0, [Validators.required, Validators.min(0), Validators.max(100)]]
  });
  templateResult: RegistrationForm | null = null;
  reactiveResult: RegistrationForm | null = null;
  statusMessage = '';
  saving = false;

  submitTemplate(): void {
    this.templateResult = { ...this.templateModel };
    this.submitToApi(this.templateModel);
    this.templateModel = blankForm();
  }
  submitReactive(): void {
    if (this.reactiveForm.invalid) { this.reactiveForm.markAllAsTouched(); return; }
    const value = this.reactiveForm.getRawValue();
    this.reactiveResult = { ...value };
    this.submitToApi(value);
    this.reactiveForm.reset(blankForm());
  }
  isInvalid(name: keyof RegistrationForm): boolean {
    const control = this.reactiveForm.controls[name];
    return control.invalid && (control.dirty || control.touched);
  }
  private submitToApi(value: RegistrationForm): void {
    this.saving = true;
    this.statusMessage = 'Submitting to Spring Boot…';
    this.api.submit({ studentName: value.studentName, department: value.department, email: value.email, marks: value.marks }).subscribe({
      next: student => { this.statusMessage = `Saved in Spring Boot as student #${student.studentId}. Roll number and gender are shown locally; the current backend model stores name, department, email, and marks.`; this.saving = false; this.cdr.markForCheck(); },
      error: error => { this.statusMessage = `API submission failed (${error.status || 'network error'}). Check that the Spring Boot service is running.`; this.saving = false; this.cdr.markForCheck(); }
    });
  }
}
