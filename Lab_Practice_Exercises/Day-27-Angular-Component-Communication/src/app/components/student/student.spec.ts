import { ComponentFixture, TestBed } from '@angular/core/testing';
import { Student } from './student';

describe('Student parent', () => {
  let component: Student;
  let fixture: ComponentFixture<Student>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({ imports: [Student] }).compileComponents();
    fixture = TestBed.createComponent(Student);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('renders one reusable child for every student', () => {
    expect(fixture.nativeElement.querySelectorAll('app-student-card')).toHaveLength(3);
  });

  it('handles the selected event from a child card', () => {
    fixture.nativeElement.querySelector('app-student-card button').click();
    fixture.detectChanges();
    expect(component.selectedStudent?.name).toBe('Asha Rao');
    expect(fixture.nativeElement.textContent).toContain('Selected: Asha Rao');
  });
});
