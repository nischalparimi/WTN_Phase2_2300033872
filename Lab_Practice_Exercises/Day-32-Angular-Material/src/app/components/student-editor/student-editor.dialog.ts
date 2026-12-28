import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { MAT_DIALOG_DATA, MatDialogModule, MatDialogRef } from '@angular/material/dialog';
import { MatButtonModule } from '@angular/material/button';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { StudentDraft, StudentRecord } from '../../services/student.model';

@Component({
  selector: 'app-student-editor-dialog',
  imports: [FormsModule, MatDialogModule, MatButtonModule, MatFormFieldModule, MatInputModule],
  template: `<h2 mat-dialog-title>{{ original ? 'Edit student' : 'Add student' }}</h2><mat-dialog-content><form #formRef="ngForm" class="editor-form"><mat-form-field appearance="outline"><mat-label>Student name</mat-label><input matInput name="studentName" required minlength="3" [(ngModel)]="form.studentName" /></mat-form-field><mat-form-field appearance="outline"><mat-label>Department</mat-label><input matInput name="department" required [(ngModel)]="form.department" /></mat-form-field><mat-form-field appearance="outline"><mat-label>Email</mat-label><input matInput name="email" type="email" required email [(ngModel)]="form.email" /></mat-form-field><mat-form-field appearance="outline"><mat-label>Marks</mat-label><input matInput name="marks" type="number" required min="0" max="100" [(ngModel)]="form.marks" /></mat-form-field></form></mat-dialog-content><mat-dialog-actions align="end"><button mat-button type="button" (click)="close()">Cancel</button><button mat-flat-button type="button" [disabled]="formRef.invalid" (click)="save()">Save</button></mat-dialog-actions>`,
  styles: [`.editor-form{display:grid;min-width:min(25rem,70vw);padding-top:.4rem}.editor-form mat-form-field{width:100%}mat-dialog-actions{gap:.5rem}`]
})
export class StudentEditorDialog {
  private readonly dialogRef = inject(MatDialogRef<StudentEditorDialog, StudentDraft | undefined>);
  readonly original = inject<StudentRecord | null>(MAT_DIALOG_DATA);
  form: StudentDraft = this.original
    ? { studentName: this.original.studentName, department: this.original.department, email: this.original.email, marks: this.original.marks }
    : { studentName: '', department: '', email: '', marks: 0 };
  close(): void { this.dialogRef.close(); }
  save(): void { this.dialogRef.close({ ...this.form }); }
}
