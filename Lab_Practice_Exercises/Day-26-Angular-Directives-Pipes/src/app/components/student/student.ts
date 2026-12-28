import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CurrencyPipe, DatePipe, DecimalPipe, LowerCasePipe, NgClass, NgFor, NgIf, NgStyle, NgSwitch, NgSwitchCase, NgSwitchDefault, UpperCasePipe } from '@angular/common';

type StudentRecord = { id: number; name: string; department: string; marks: number; enrolledOn: Date; fee: number; active: boolean };

@Component({
  selector: 'app-student',
  imports: [FormsModule, NgIf, NgFor, NgSwitch, NgSwitchCase, NgSwitchDefault, NgClass, NgStyle, UpperCasePipe, LowerCasePipe, DatePipe, CurrencyPipe, DecimalPipe],
  templateUrl: './student.html',
  styleUrl: './student.css'
})
export class Student {
  readonly departments = ['All', 'Computer Science', 'Information Technology', 'Electronics'];
  selectedDepartment = 'All';
  viewMode: 'cards' | 'table' = 'cards';
  readonly today = new Date('2026-12-28T00:00:00');
  readonly students: StudentRecord[] = [
    { id: 101, name: 'Asha Rao', department: 'Computer Science', marks: 86.25, enrolledOn: new Date('2025-07-14T00:00:00'), fee: 45000, active: true },
    { id: 102, name: 'Rahul Sen', department: 'Information Technology', marks: 72.5, enrolledOn: new Date('2025-08-02T00:00:00'), fee: 42000, active: true },
    { id: 103, name: 'Meera Das', department: 'Electronics', marks: 91.75, enrolledOn: new Date('2025-07-21T00:00:00'), fee: 47000, active: false }
  ];

  get filteredStudents(): StudentRecord[] {
    return this.selectedDepartment === 'All' ? this.students : this.students.filter(student => student.department === this.selectedDepartment);
  }

  setDepartment(event: Event): void {
    this.selectedDepartment = (event.target as HTMLSelectElement).value;
  }
}


