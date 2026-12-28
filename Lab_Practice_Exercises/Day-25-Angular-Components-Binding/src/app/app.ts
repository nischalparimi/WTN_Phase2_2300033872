import { Component } from '@angular/core';
import { Student } from './components/student/student';

@Component({ selector: 'app-root', imports: [Student], templateUrl: './app.html', styleUrl: './app.css' })
export class App {}
