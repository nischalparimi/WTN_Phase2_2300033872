import { ComponentFixture, TestBed } from '@angular/core/testing';
import { By } from '@angular/platform-browser';
import { StudentLifecycle } from '../student-lifecycle/student-lifecycle';
import { Student } from './student';

describe('Lifecycle demo parent', () => {
  let component: Student;
  let fixture: ComponentFixture<Student>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({ imports: [Student] }).compileComponents();
    fixture = TestBed.createComponent(Student);
    component = fixture.componentInstance;
    fixture.detectChanges();
    await fixture.whenStable();
  });

  it('runs the initial lifecycle hooks', () => {
    const child = fixture.debugElement.query(By.directive(StudentLifecycle)).componentInstance as StudentLifecycle;
    for (const hook of ['ngOnChanges', 'ngOnInit', 'ngDoCheck', 'ngAfterContentInit', 'ngAfterContentChecked', 'ngAfterViewInit', 'ngAfterViewChecked']) {
      expect(child.events.some(event => event.includes(hook))).toBe(true);
    }
  });

  it('updates the child input and destroys it from the UI', async () => {
    const buttons = fixture.nativeElement.querySelectorAll('button');
    buttons[0].click();
    await fixture.whenStable();
    expect(component.studentId).toBe(302);
    buttons[1].click();
    await fixture.whenStable();
    expect(fixture.nativeElement.textContent).toContain('Child is unmounted');
    expect(fixture.nativeElement.textContent).toContain('pending timeout cleared');
  });
});
