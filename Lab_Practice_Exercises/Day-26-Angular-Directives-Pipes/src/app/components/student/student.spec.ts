import { ComponentFixture, TestBed } from '@angular/core/testing';
import { Student } from './student';

describe('Student directory', () => {
  let component: Student;
  let fixture: ComponentFixture<Student>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({ imports: [Student] }).compileComponents();
    fixture = TestBed.createComponent(Student);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('shows all sample students by default', () => {
    expect(component.filteredStudents).toHaveLength(3);
    expect(fixture.nativeElement.textContent).toContain('ASHA RAO');
  });

  it('filters students by department', () => {
    component.selectedDepartment = 'Electronics';
    expect(component.filteredStudents.map(student => student.name)).toEqual(['Meera Das']);
  });
});
