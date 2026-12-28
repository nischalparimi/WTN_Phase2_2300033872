import { provideHttpClient } from '@angular/common/http';
import { provideHttpClientTesting, HttpTestingController } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';
import { StudentRegistrationService } from './student-registration.service';

describe('StudentRegistrationService', () => {
  let service: StudentRegistrationService;
  let http: HttpTestingController;
  beforeEach(() => {
    TestBed.configureTestingModule({ providers: [provideHttpClient(), provideHttpClientTesting()] });
    service = TestBed.inject(StudentRegistrationService);
    http = TestBed.inject(HttpTestingController);
  });
  afterEach(() => http.verify());
  it('posts supported registration fields to Spring Boot', () => {
    service.submit({ studentName: 'Asha Rao', department: 'Computer Science', email: 'asha@example.com', marks: 86 }).subscribe(result => expect(result.studentId).toBe(7));
    const request = http.expectOne('/api/students');
    expect(request.request.method).toBe('POST');
    expect(request.request.body.studentName).toBe('Asha Rao');
    request.flush({ studentId: 7, studentName: 'Asha Rao', department: 'Computer Science', email: 'asha@example.com', marks: 86 });
  });
});
