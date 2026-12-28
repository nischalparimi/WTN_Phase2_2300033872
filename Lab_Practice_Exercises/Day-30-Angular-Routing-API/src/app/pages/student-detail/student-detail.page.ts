import { CommonModule } from '@angular/common';
import { ChangeDetectorRef, Component, OnInit, inject } from '@angular/core';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { StudentApiService } from '../../services/student-api.service';
import { StudentRecord } from '../../services/student.model';

@Component({ selector: 'app-student-detail-page', imports: [CommonModule, RouterLink], template: `<section class="panel"><a routerLink="/students">← All students</a>@if (loading) { <p class="notice">Loading student…</p> } @else if (error) { <p class="error" role="alert">{{ error }}</p> } @else if (student) { <p class="eyebrow">Student #{{ student.studentId }}</p><h1>{{ student.studentName }}</h1><dl><dt>Department</dt><dd>{{ student.department }}</dd><dt>Email</dt><dd>{{ student.email }}</dd><dt>Marks</dt><dd>{{ student.marks }}</dd></dl> }</section>` })
export class StudentDetailPage implements OnInit {
  private readonly route = inject(ActivatedRoute);
  private readonly api = inject(StudentApiService);
  private readonly cdr = inject(ChangeDetectorRef);
  student?: StudentRecord;
  loading = true;
  error = '';
  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    if (!Number.isInteger(id) || id < 1) { this.error = 'The student ID is invalid.'; this.loading = false; return; }
    this.api.getStudentById(id).subscribe({
      next: student => { this.student = student; this.loading = false; this.cdr.markForCheck(); },
      error: error => { this.error = error.status === 404 ? 'Student not found.' : 'Could not reach the student API.'; this.loading = false; this.cdr.markForCheck(); }
    });
  }
}
