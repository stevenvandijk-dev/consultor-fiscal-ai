import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { TaxService } from './tax.service';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css',
})
export class AppComponent {
  question = '';
  language = 'es';
  answer = '';
  error = '';
  loading = false;

  constructor(private tax: TaxService) {}

  send(): void {
    const q = this.question.trim();
    if (!q || this.loading) return;
    this.loading = true;
    this.answer = '';
    this.error = '';
    this.tax.ask(q, this.language).subscribe({
      next: (r) => {
        this.answer = r.answer ?? '';
        this.error = r.error ?? '';
        this.loading = false;
      },
      error: (e) => {
        this.error = 'Network error: ' + (e?.message ?? 'unknown');
        this.loading = false;
      },
    });
  }
}
