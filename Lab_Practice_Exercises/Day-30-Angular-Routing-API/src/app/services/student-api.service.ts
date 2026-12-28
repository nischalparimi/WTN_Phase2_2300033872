import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { StudentDraft, StudentRecord } from './student.model';

@Injectable({ providedIn: 'root' })
export class StudentApiService {
  private readonly http = inject(HttpClient);
  private readonly endpoint = '/api/students';
  getStudents(): Observable<StudentRecord[]> { return this.http.get<StudentRecord[]>(this.endpoint); }
  getStudentById(id: number): Observable<StudentRecord> { return this.http.get<StudentRecord>(`${this.endpoint}/${id}`); }
  addStudent(student: StudentDraft): Observable<StudentRecord> { return this.http.post<StudentRecord>(this.endpoint, student); }
}
