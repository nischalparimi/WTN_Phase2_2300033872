import { CommonModule } from '@angular/common';
import { ChangeDetectorRef, Component, OnInit, inject } from '@angular/core';
import { RouterLink } from '@angular/router';
import { StudentApiService } from '../../services/student-api.service';
import { StudentRecord } from '../../services/student.model';

@Component({ selector: 'app-students-page', imports: [CommonModule, RouterLink], template: `<section class="panel"><div class="heading"><div><p class="eyebrow">HTTP Client · Spring Boot · MySQL</p><h1>Students</h1></div><a class="button-link" routerLink="/add-student">Add student</a></div>
@if (loading) { <p class="notice">Loading student records…</p> }
@if (error) { <p class="error" role="alert">{{ error }}</p><button type="button" (click)="load()">Retry</button> }
@if (!loading && !error) { <p class="notice">{{ students.length }} record(s) received from the API.</p><div class="table-wrap"><table><thead><tr><th>ID</th><th>Name</th><th>Department</th><th>Email</th><th>Marks</th></tr></thead><tbody>@for (student of students; track student.studentId) { <tr><td>{{ student.studentId }}</td><td><a [routerLink]="['/students', student.studentId]">{{ student.studentName }}</a></td><td>{{ student.department }}</td><td>{{ student.email }}</td><td>{{ student.marks }}</td></tr> } @empty { <tr><td colspan="5">No records returned.</td></tr> }</tbody></table></div> }
</section>` })
export class StudentsPage implements OnInit {
  private readonly api = inject(StudentApiService);
  private readonly cdr = inject(ChangeDetectorRef);
  students: StudentRecord[] = [];
  loading = true;
  error = '';
  ngOnInit(): void { this.load(); }
  load(): void {
    this.loading = true; this.error = '';
    this.api.getStudents().subscribe({
      next: students => { this.students = students; this.loading = false; this.cdr.markForCheck(); },
      error: error => { this.error = `Could not load students (${error.status || 'network error'}). Check the Spring API and try again.`; this.loading = false; this.cdr.markForCheck(); }
    });
  }
}
