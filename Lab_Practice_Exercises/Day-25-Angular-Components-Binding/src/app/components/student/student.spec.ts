import { ComponentFixture, TestBed } from '@angular/core/testing';
import { Student } from './student';

describe('Student', () => {
  let component: Student;
  let fixture: ComponentFixture<Student>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({ imports: [Student] }).compileComponents();
    fixture = TestBed.createComponent(Student);
    component = fixture.componentInstance;
    fixture.detectChanges();
    await fixture.whenStable();
  });

  it('renders the initial profile with interpolation', () => {
    expect(fixture.nativeElement.textContent).toContain('Asha Rao');
    expect(fixture.nativeElement.textContent).toContain('86 marks');
  });

  it('toggles the summary from the button click', async () => {
    fixture.nativeElement.querySelector('button').click();
    await fixture.whenStable();
    expect(component.profileVisible).toBe(false);
    expect(fixture.nativeElement.querySelector('.result').classList).toContain('hidden');
  });
});
