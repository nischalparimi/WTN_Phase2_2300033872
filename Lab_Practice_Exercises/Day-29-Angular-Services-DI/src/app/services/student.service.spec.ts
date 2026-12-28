import { TestBed } from '@angular/core/testing';
import { StudentService } from './student.service';

describe('StudentService', () => {
  let service: StudentService;
  beforeEach(() => { TestBed.configureTestingModule({}); service = TestBed.inject(StudentService); });
  it('returns and looks up student records', () => {
    expect(service.getStudents()).toHaveLength(3);
    expect(service.getStudentById(402)?.name).toBe('Rahul Sen');
    expect(service.getStudentById(999)).toBeUndefined();
  });
  it('adds, updates, and deletes a student', () => {
    const added = service.addStudent({ name: 'Dev Patel', department: 'Computer Science', email: 'dev@example.com' });
    expect(added.id).toBe(404);
    expect(service.updateStudent(added.id, { name: 'Dev P.', department: 'IT', email: 'dev.p@example.com' })).toBe(true);
    expect(service.getStudentById(added.id)?.name).toBe('Dev P.');
    expect(service.deleteStudent(added.id)).toBe(true);
    expect(service.getStudentById(added.id)).toBeUndefined();
  });
});
