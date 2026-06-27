import { Component, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { TaxService } from './tax.service';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './app.html',
  styleUrl: './app.css',
})
export class App {
  question = '';
  language = 'es';
  answer = signal('');
  error = signal('');
  loading = signal(false);

  constructor(private tax: TaxService) {}

  send(): void {
    const q = this.question.trim();
    if (!q || this.loading()) return;
    this.loading.set(true);
    this.answer.set('');
    this.error.set('');
    this.tax.ask(q, this.language).subscribe({
      next: (r) => {
        this.answer.set(r.answer ?? '');
        this.error.set(r.error ?? '');
        this.loading.set(false);
      },
      error: (e) => {
        this.error.set('Network error: ' + (e?.message ?? 'unknown'));
        this.loading.set(false);
      },
    });
  }
}
