import { Component } from '@angular/core';
import { Result } from '../../models/result.model';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';

@Component({
  selector: 'app-result',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './result.component.html',
  styleUrl: './result.component.css'
})
export class ResultComponent {
  result!:Result;
  constructor(private router:Router) { } 
  ngOnInit(): void {
    const storedResult = localStorage.getItem('quizResult');
    if (storedResult) {
      this.result = JSON.parse(storedResult);
    }
    console.log(this.result);
  }

  goHome() {
    localStorage.clear()
    this.router.navigate(['/']);
  }
}
