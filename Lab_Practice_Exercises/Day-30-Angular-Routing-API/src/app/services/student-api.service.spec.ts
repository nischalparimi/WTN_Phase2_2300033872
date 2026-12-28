import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';
import { StudentApiService } from './student-api.service';

describe('StudentApiService', () => {
  let service: StudentApiService;
  let http: HttpTestingController;
  beforeEach(() => {
    TestBed.configureTestingModule({ providers: [provideHttpClient(), provideHttpClientTesting()] });
    service = TestBed.inject(StudentApiService);
    http = TestBed.inject(HttpTestingController);
  });
  afterEach(() => http.verify());
  it('loads the list from the same-origin API proxy', () => {
    service.getStudents().subscribe(students => expect(students).toHaveLength(1));
    const request = http.expectOne('/api/students');
    expect(request.request.method).toBe('GET');
    request.flush([{ studentId: 1, studentName: 'Asha Rao', department: 'CS', email: 'asha@example.com', marks: 86 }]);
  });
  it('loads details and posts a new student', () => {
    service.getStudentById(4).subscribe(student => expect(student.studentName).toBe('Meera Das'));
    const detail = http.expectOne('/api/students/4');
    expect(detail.request.method).toBe('GET');
    detail.flush({ studentId: 4, studentName: 'Meera Das', department: 'IT', email: 'meera@example.com', marks: 90 });
    service.addStudent({ studentName: 'Dev Patel', department: 'CS', email: 'dev@example.com', marks: 88 }).subscribe();
    const create = http.expectOne('/api/students');
    expect(create.request.method).toBe('POST');
    create.flush({ studentId: 5, studentName: 'Dev Patel', department: 'CS', email: 'dev@example.com', marks: 88 });
  });
});
