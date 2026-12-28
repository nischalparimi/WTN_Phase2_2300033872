import { provideHttpClient } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';
import { Student } from './student';
import { HttpTestingController } from '@angular/common/http/testing';

describe('Material student dashboard', () => {
  let fixture: ReturnType<typeof TestBed.createComponent<Student>>;
  let http: HttpTestingController;
  beforeEach(async () => {
    await TestBed.configureTestingModule({ imports: [Student], providers: [provideHttpClient(), provideHttpClientTesting()] }).compileComponents();
    fixture = TestBed.createComponent(Student);
    http = TestBed.inject(HttpTestingController);
    fixture.detectChanges();
    http.expectOne('/api/students').flush([{ studentId: 1, studentName: 'Asha Rao', department: 'Computer Science', email: 'asha@example.com', marks: 86 }]);
    fixture.detectChanges();
  });
  afterEach(() => http.verify());
  it('shows records in the Material table', () => {
    expect(fixture.nativeElement.textContent).toContain('Asha Rao');
    expect(fixture.nativeElement.querySelector('mat-paginator')).toBeTruthy();
  });
  it('filters the table by search text', () => {
    const component = fixture.componentInstance;
    component.applyFilter('Computer Science');
    expect(component.dataSource.filteredData).toHaveLength(1);
    component.applyFilter('nobody');
    expect(component.dataSource.filteredData).toHaveLength(0);
  });
});
