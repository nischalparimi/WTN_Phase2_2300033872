import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { Student } from './student';

describe('Student forms', () => {
  let component: Student;
  let fixture: ComponentFixture<Student>;
  let http: HttpTestingController;
  beforeEach(async () => {
    await TestBed.configureTestingModule({ imports: [Student], providers: [provideHttpClient(), provideHttpClientTesting()] }).compileComponents();
    fixture = TestBed.createComponent(Student);
    component = fixture.componentInstance;
    http = TestBed.inject(HttpTestingController);
    fixture.detectChanges();
  });
  afterEach(() => http.verify());
  it('starts with required reactive controls invalid', () => {
    expect(component.reactiveForm.invalid).toBe(true);
    expect(component.reactiveForm.controls.studentName.hasError('required')).toBe(true);
  });
  it('submits a valid reactive form to Spring Boot', () => {
    component.reactiveForm.setValue({ studentName: 'Asha Rao', rollNumber: '2300033872', email: 'asha@example.com', department: 'Computer Science', gender: 'Female', marks: 86 });
    component.submitReactive();
    const request = http.expectOne('/api/students');
    expect(request.request.body.rollNumber).toBeUndefined();
    expect(request.request.body.studentName).toBe('Asha Rao');
    request.flush({ studentId: 9, studentName: 'Asha Rao', department: 'Computer Science', email: 'asha@example.com', marks: 86 });
    expect(component.statusMessage).toContain('student #9');
  });
});
