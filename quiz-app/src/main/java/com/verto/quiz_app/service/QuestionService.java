package com.verto.quiz_app.service;

import java.util.List;

import com.verto.quiz_app.dto.Answer;
import com.verto.quiz_app.dto.Result;
import com.verto.quiz_app.entity.Question;

public interface  QuestionService {
    public List<Question> getAllQuestions();
    Result calculateResult(List<Answer> answers);

    
}
