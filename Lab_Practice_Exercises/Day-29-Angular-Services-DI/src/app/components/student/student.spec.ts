import { ComponentFixture, TestBed } from '@angular/core/testing';
import { Student } from './student';

describe('Student management component', () => {
  let component: Student;
  let fixture: ComponentFixture<Student>;
  beforeEach(async () => {
    await TestBed.configureTestingModule({ imports: [Student] }).compileComponents();
    fixture = TestBed.createComponent(Student);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });
  it('renders service-provided student rows', () => {
    expect(fixture.nativeElement.querySelectorAll('tbody tr')).toHaveLength(3);
    expect(fixture.nativeElement.textContent).toContain('Asha Rao');
  });
  it('filters students and adds a record through the injected service', () => {
    component.search = 'Rahul';
    expect(component.filteredStudents.map(student => student.name)).toEqual(['Rahul Sen']);
    component.search = '';
    component.form = { name: 'Dev Patel', department: 'Computer Science', email: 'dev@example.com' };
    component.save();
    expect(component.students).toHaveLength(4);
    expect(component.message).toContain('Added Dev Patel');
  });
});
