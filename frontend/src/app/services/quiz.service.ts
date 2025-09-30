import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Question } from '../models/question.model';
import { Result } from '../models/result.model';
import { Answer } from '../models/answer.model';

@Injectable({
  providedIn: 'root'
})
export class QuizService {

  private baseUrl = 'http://localhost:8080/api/verto-quiz';


  constructor(private http: HttpClient) {}

  getQuestions():Observable<Question[]> {
    return this.http.get<Question[]>(`${this.baseUrl}/questions`);
  }
  submitAnswers(answers: Answer[]): Observable<Result> {
  return this.http.post<Result>(`${this.baseUrl}/submit`, answers);
}
}
