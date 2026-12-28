import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-student',
  imports: [FormsModule],
  templateUrl: './student.html',
  styleUrl: './student.css'
})
export class Student {
  studentName = 'Asha Rao';
  department = 'Computer Science';
  marks = 86;
  profileVisible = true;

  toggleProfile(): void {
    this.profileVisible = !this.profileVisible;
  }
}
