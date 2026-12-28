import { AfterViewInit, ChangeDetectorRef, Component, ViewChild, inject } from '@angular/core';
import { MatButtonModule } from '@angular/material/button';
import { MatDialog, MatDialogModule } from '@angular/material/dialog';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatIconModule } from '@angular/material/icon';
import { MatInputModule } from '@angular/material/input';
import { MatPaginator, MatPaginatorModule } from '@angular/material/paginator';
import { MatSidenavModule } from '@angular/material/sidenav';
import { MatSort, MatSortModule } from '@angular/material/sort';
import { MatTableDataSource, MatTableModule } from '@angular/material/table';
import { MatToolbarModule } from '@angular/material/toolbar';
import { StudentEditorDialog } from '../student-editor/student-editor.dialog';
import { StudentApiService } from '../../services/student-api.service';
import { StudentDraft, StudentRecord } from '../../services/student.model';

@Component({ selector: 'app-student', imports: [MatButtonModule, MatDialogModule, MatFormFieldModule, MatIconModule, MatInputModule, MatPaginatorModule, MatSidenavModule, MatSortModule, MatTableModule, MatToolbarModule], templateUrl: './student.html', styleUrl: './student.css' })
export class Student implements AfterViewInit {
  private readonly api = inject(StudentApiService);
  private readonly dialog = inject(MatDialog);
  private readonly cdr = inject(ChangeDetectorRef);
  @ViewChild(MatPaginator) paginator!: MatPaginator;
  @ViewChild(MatSort) sort!: MatSort;
  readonly columns = ['studentId', 'studentName', 'department', 'email', 'marks', 'actions'];
  readonly dataSource = new MatTableDataSource<StudentRecord>([]);
  loading = true;
  error = '';
  message = '';
  constructor() {
    this.dataSource.filterPredicate = (student, query) => `${student.studentId} ${student.studentName} ${student.department} ${student.email} ${student.marks}`.toLowerCase().includes(query);
    this.load();
  }
  ngAfterViewInit(): void { this.dataSource.paginator = this.paginator; this.dataSource.sort = this.sort; }
  applyFilter(value: string): void { this.dataSource.filter = value.trim().toLowerCase(); this.dataSource.paginator?.firstPage(); }
  load(): void {
    this.loading = true; this.error = '';
    this.api.getStudents().subscribe({
      next: students => { this.dataSource.data = students; this.loading = false; this.cdr.markForCheck(); },
      error: error => { this.error = `Could not load students (${error.status || 'network error'}).`; this.loading = false; this.cdr.markForCheck(); }
    });
  }
  openEditor(student?: StudentRecord): void {
    this.dialog.open(StudentEditorDialog, { data: student ?? null, width: '34rem', autoFocus: 'first-tabbable' }).afterClosed().subscribe(draft => {
      if (!draft) return;
      const request = student ? this.api.updateStudent(student.studentId, draft) : this.api.createStudent(draft);
      request.subscribe({
        next: saved => { this.message = `Saved ${saved.studentName}.`; this.load(); this.cdr.markForCheck(); },
        error: error => { this.message = `Save failed (${error.status || 'network error'}).`; this.cdr.markForCheck(); }
      });
    });
  }
  delete(student: StudentRecord): void {
    this.api.deleteStudent(student.studentId).subscribe({
      next: () => { this.message = `Deleted ${student.studentName}.`; this.load(); this.cdr.markForCheck(); },
      error: error => { this.message = `Delete failed (${error.status || 'network error'}).`; this.cdr.markForCheck(); }
    });
  }
}
