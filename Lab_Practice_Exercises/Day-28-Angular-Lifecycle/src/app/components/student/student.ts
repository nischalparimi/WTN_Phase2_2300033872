import { Component } from '@angular/core';
import { StudentLifecycle } from '../student-lifecycle/student-lifecycle';

@Component({ selector: 'app-student', imports: [StudentLifecycle], templateUrl: './student.html', styleUrl: './student.css' })
export class Student {
  mounted = true;
  studentId = 301;
  lastDestroyed = '';
  changeStudent(): void { this.studentId = this.studentId === 301 ? 302 : 301; }
  onDestroyed(message: string): void { this.lastDestroyed = message; }
}
