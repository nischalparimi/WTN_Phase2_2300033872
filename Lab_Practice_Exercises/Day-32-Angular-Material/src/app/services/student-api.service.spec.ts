import { provideHttpClient } from '@angular/common/http';
import { provideHttpClientTesting, HttpTestingController } from '@angular/common/http/testing';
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
  it('requests student rows', () => {
    service.getStudents().subscribe(rows => expect(rows).toHaveLength(1));
    const request = http.expectOne('/api/students');
    expect(request.request.method).toBe('GET');
    request.flush([{ studentId: 1, studentName: 'Asha', department: 'CS', email: 'a@example.com', marks: 80 }]);
  });
  it('creates, updates, and deletes students', () => {
    const draft = { studentName: 'Meera', department: 'IT', email: 'm@example.com', marks: 90 };
    service.createStudent(draft).subscribe();
    const create = http.expectOne('/api/students'); expect(create.request.method).toBe('POST'); create.flush({ studentId: 2, ...draft });
    service.updateStudent(2, draft).subscribe();
    const update = http.expectOne('/api/students/2'); expect(update.request.method).toBe('PUT'); update.flush({ studentId: 2, ...draft });
    service.deleteStudent(2).subscribe();
    const remove = http.expectOne('/api/students/2'); expect(remove.request.method).toBe('DELETE'); remove.flush(null);
  });
});
