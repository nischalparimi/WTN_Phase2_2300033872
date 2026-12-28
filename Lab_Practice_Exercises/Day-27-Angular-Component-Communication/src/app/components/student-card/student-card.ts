import { Component, EventEmitter, Input, Output } from '@angular/core';

export interface StudentRecord { id: number; name: string; department: string; marks: number; }

@Component({
  selector: 'app-student-card',
  template: `<article class="card"><div class="avatar">{{ student.name.charAt(0) }}</div><div class="details"><h3>{{ student.name }}</h3><p>{{ student.department }} · {{ student.marks }} marks</p></div><button type="button" (click)="selected.emit(student)">View profile</button></article>`,
  styles: [`.card{display:flex;align-items:center;gap:1rem;padding:1rem;border:1px solid #d6e4df;border-radius:.8rem;background:#fff}.avatar{display:grid;place-items:center;width:2.5rem;height:2.5rem;border-radius:50%;background:#def4eb;color:#146b57;font-weight:800}.details{flex:1}h3,p{margin:.15rem 0}p{color:#687a73}button{border:0;border-radius:.45rem;padding:.65rem .8rem;background:#146b57;color:white;font:inherit;cursor:pointer}`]
})
export class StudentCard {
  @Input({ required: true }) student!: StudentRecord;
  @Output() selected = new EventEmitter<StudentRecord>();
}
