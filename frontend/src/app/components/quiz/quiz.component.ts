import { Component } from '@angular/core';
import { Answer } from '../../models/answer.model';
import { Question } from '../../models/question.model';
import { Router } from '@angular/router';
import { QuizService } from '../../services/quiz.service';
import { interval, Subscription } from 'rxjs';
import { Result } from '../../models/result.model';
import { CommonModule } from '@angular/common';
import { MatButtonModule } from '@angular/material/button';

@Component({
  selector: 'app-quiz',
  standalone: true,
  imports: [CommonModule, MatButtonModule],
  templateUrl: './quiz.component.html',
  styleUrl: './quiz.component.css'
})
export class QuizComponent {
  answers:Answer[]=[];
  questions:Question[]=[];
  timerValue=60;
  currentQuestionIndex=0;
  private timerSubscription!: Subscription;
  constructor(private quizService: QuizService,private router:Router) { }
  ngOnInit(): void {
    // this.startTimer();
    this.loadQuestions();
  }
  goToNextQuestion(){
    if(this.currentQuestionIndex<this.questions.length-1){
      this.currentQuestionIndex++;
      this.resetTimer();
    }
    else{
      this.submit();
    }
    

  }
  goToPreviousQuestion(){
    if(this.currentQuestionIndex>0){
      this.currentQuestionIndex--;
      this.resetTimer();
    }
  }
  resetTimer() {
    if (this.timerSubscription) {
      this.timerSubscription.unsubscribe();
    }
    this.startTimer();
  }
  startTimer() {
    this.timerValue = 60;
    this.timerSubscription = interval(1000).subscribe(() => {
      this.timerValue--;
      if (this.timerValue <= 0) {
        this.timerSubscription.unsubscribe();
        if (this.currentQuestionIndex < this.questions.length - 1) {
          this.goToNextQuestion();
        } else {
          this.submit(); 
        }
      }
    });
  }

  loadQuestions(){
    this.answers=[];
    this.quizService.getQuestions().subscribe((data)=>{
      this.questions=data;
      this.startTimer();
    });

  }
  selectOption(option:string){
    const questionId=this.questions[this.currentQuestionIndex].id;
    const existing= this.answers.find(a=>a.questionId===questionId);
    if(existing){
      existing.selectedOption=option;
    }
    else{
      this.answers.push({questionId,selectedOption:option});
    }
  }
  isOptionSelected(option:string):boolean{
    const questionId=this.questions[this.currentQuestionIndex].id;
    const existing= this.answers.find(a=>a.questionId===questionId);
    return existing?.selectedOption===option;
  }
  submit(){
    const allAnswers: Answer[] = this.questions.map(q => {
    const existing = this.answers.find(a => a.questionId === q.id);
    return {
      questionId: q.id,
      selectedOption: existing ? existing.selectedOption : '' 
    };
  });

  this.quizService.submitAnswers(allAnswers).subscribe((result: Result) => {
    localStorage.setItem('quizResult', JSON.stringify(result));
    this.router.navigate(['/result']);
  });
 

  }






}
