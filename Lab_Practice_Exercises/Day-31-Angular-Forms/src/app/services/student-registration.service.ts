import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { StudentApiPayload, StudentCreated } from './registration.model';

@Injectable({ providedIn: 'root' })
export class StudentRegistrationService {
  private readonly http = inject(HttpClient);
  submit(payload: StudentApiPayload): Observable<StudentCreated> {
    return this.http.post<StudentCreated>('/api/students', payload);
  }
}
