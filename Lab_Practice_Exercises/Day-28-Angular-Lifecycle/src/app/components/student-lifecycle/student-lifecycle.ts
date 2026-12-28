import { NgFor } from '@angular/common';
import { AfterContentChecked, AfterContentInit, AfterViewChecked, AfterViewInit, Component, DoCheck, EventEmitter, Input, OnChanges, OnDestroy, OnInit, Output, SimpleChanges, ViewChild } from '@angular/core';

@Component({
  selector: 'app-student-lifecycle',
  imports: [NgFor],
  template: `<article class="lifecycle-card"><div class="student"><p class="eyebrow">Lifecycle demo</p><h2>Student {{ studentId }}</h2><label>Child view input <input #nameInput [value]="'Learner ' + studentId" readonly /></label><div class="projected"><ng-content /></div></div><div class="hooks"><h3>Hook trace</h3><ol><li *ngFor="let event of events">{{ event }}</li></ol></div></article>`,
  styles: [`.lifecycle-card{display:grid;grid-template-columns:1fr 1.2fr;gap:1rem;padding:1.2rem;background:#fff;border:1px solid #d6e4df;border-radius:1rem}.eyebrow{margin:0;color:#147b65;text-transform:uppercase;letter-spacing:.1em;font-size:.75rem;font-weight:700}h2{margin:.2rem 0 .8rem}label{display:grid;gap:.4rem;font-weight:650}input{padding:.65rem;border:1px solid #becfc8;border-radius:.4rem;font:inherit}.projected{margin-top:1rem;padding:.7rem;background:#eef6f2;border-radius:.5rem}.hooks{max-height:23rem;overflow:auto}.hooks h3{margin:.1rem 0}.hooks ol{padding-left:1.5rem;margin:.4rem 0}.hooks li{padding:.2rem 0;color:#52645e;font-size:.86rem}@media(max-width:700px){.lifecycle-card{grid-template-columns:1fr}}`]
})
export class StudentLifecycle implements OnChanges, OnInit, DoCheck, AfterContentInit, AfterContentChecked, AfterViewInit, AfterViewChecked, OnDestroy {
  @Input({ required: true }) studentId = 0;
  @Output() destroyed = new EventEmitter<string>();
  @ViewChild('nameInput') nameInput?: { nativeElement: HTMLInputElement };
  readonly events: string[] = [];
  private timer: ReturnType<typeof setTimeout> | undefined;

  private record(hook: string): void {
    const entry = `${new Date().toLocaleTimeString()} — ${hook}`;
    this.events.push(entry);
    if (this.events.length > 14) this.events.shift();
    console.log(`[StudentLifecycle] ${hook}`);
  }

  ngOnChanges(changes: SimpleChanges): void { this.record(`ngOnChanges (studentId: ${changes['studentId']?.currentValue})`); }
  ngOnInit(): void { this.record('ngOnInit'); this.timer = setTimeout(() => this.record('timeout callback completed'), 1000); }
  ngDoCheck(): void { this.record('ngDoCheck'); }
  ngAfterContentInit(): void { this.record('ngAfterContentInit'); }
  ngAfterContentChecked(): void { this.record('ngAfterContentChecked'); }
  ngAfterViewInit(): void { this.record(`ngAfterViewInit (view input ${this.nameInput?.nativeElement.value})`); }
  ngAfterViewChecked(): void { this.record('ngAfterViewChecked'); }
  ngOnDestroy(): void { if (this.timer) clearTimeout(this.timer); this.record('ngOnDestroy (timer cleared)'); this.destroyed.emit(`Student ${this.studentId} child destroyed; pending timeout cleared.`); }
}

