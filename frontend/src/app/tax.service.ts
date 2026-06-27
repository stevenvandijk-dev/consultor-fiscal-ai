import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface AskResponse {
  answer: string | null;
  error: string | null;
}

@Injectable({ providedIn: 'root' })
export class TaxService {
  // Spring Boot backend
  private readonly baseUrl = 'http://localhost:8080/api';

  constructor(private http: HttpClient) {}

  ask(question: string, language: string): Observable<AskResponse> {
    return this.http.post<AskResponse>(`${this.baseUrl}/ask`, { question, language });
  }
}
