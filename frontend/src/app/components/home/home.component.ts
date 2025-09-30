import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatButtonModule } from '@angular/material/button';
import { Router } from '@angular/router';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [CommonModule, MatButtonModule],
  templateUrl: './home.component.html',
  styleUrls: ['./home.component.css']

})
export class HomeComponent {
  startQuiz() {
    localStorage.clear();
    this.router.navigate(['/quiz']);
    
  }
  ngOnInit(): void {}
  constructor(private router: Router) {}

}
