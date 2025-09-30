package com.verto.quiz_app.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.verto.quiz_app.dto.Answer;
import com.verto.quiz_app.dto.QuestionDto;
import com.verto.quiz_app.dto.Result;
import com.verto.quiz_app.entity.Question;
import com.verto.quiz_app.service.QuestionService;

@RestController
@RequestMapping("/api/verto-quiz")

@CrossOrigin(origins = "http://localhost:4200")
public class QuizController {
    @Autowired
    private QuestionService questionService;    
    
    @GetMapping("/questions")
    public ResponseEntity<List<QuestionDto>> getAllQuestions(){
        List<Question> questions = questionService.getAllQuestions();
        List<QuestionDto> questionDtos = questions.stream()
        .map(q-> new QuestionDto(
            q.getId(),
            q.getQuestionText(),
            q.getOptionA(),
            q.getOptionB(),
            q.getOptionC(),
            q.getOptionD()
        )).collect(Collectors.toList());
        return ResponseEntity.ok(questionDtos);
    }
    @PostMapping("/submit")
    public ResponseEntity<Result> submitAnswers(@RequestBody List<Answer>answers){
        try{
        Result result = questionService.calculateResult(answers);
        return ResponseEntity.ok(result);
        }
        catch(RuntimeException e){
            return ResponseEntity.badRequest().build();
        }
    }
    
}
