import { Routes } from '@angular/router';
import { AddStudentPage } from './pages/add-student/add-student.page';
import { HomePage } from './pages/home/home.page';
import { StudentDetailPage } from './pages/student-detail/student-detail.page';
import { StudentsPage } from './pages/students/students.page';

export const routes: Routes = [
  { path: 'home', component: HomePage },
  { path: 'students', component: StudentsPage },
  { path: 'students/:id', component: StudentDetailPage },
  { path: 'add-student', component: AddStudentPage },
  { path: '', pathMatch: 'full', redirectTo: 'home' },
  { path: '**', redirectTo: 'home' }
];
