import { Component } from '@angular/core';
import { Footer } from './components/footer/footer';
import { Header } from './components/header/header';
import { Home } from './components/home/home';
import { Student } from './components/student/student';

@Component({
  selector: 'app-root',
  imports: [Header, Footer, Home, Student],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {}
