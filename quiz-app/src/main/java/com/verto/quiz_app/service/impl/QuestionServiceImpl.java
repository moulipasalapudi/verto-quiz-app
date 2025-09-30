package com.verto.quiz_app.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.verto.quiz_app.dto.Answer;
import com.verto.quiz_app.dto.QuestionResult;
import com.verto.quiz_app.dto.Result;
import com.verto.quiz_app.entity.Question;
import com.verto.quiz_app.repository.QuestionRepository;
import com.verto.quiz_app.service.QuestionService;

@Service
public class QuestionServiceImpl implements QuestionService {

    @Autowired
    private QuestionRepository questionRepository;

    @Override
    public List<Question> getAllQuestions() {
        List<Question> questions = questionRepository.findAll();
        if(questions.isEmpty()){
            throw new RuntimeException("No questions found");
        }
        return questions;
   
    }

    @Override
    public Result calculateResult(List<Answer> answers) {
        Map<Long,Question> questionMap= questionRepository.findAll().stream()
        .collect(Collectors.toMap(Question::getId, Function.identity()));
        int score =0;

       List<QuestionResult> questionResults = new ArrayList<>();
        for(Answer answer:answers){
            Question question = questionMap.get(answer.questionId());
            if(question==null){
                throw new RuntimeException("Invalid question id: "+answer.questionId());
            }
            boolean isCorrect = !answer.selectedOption().isEmpty() && answer.selectedOption()!= null&&question.getCorrectOption().equalsIgnoreCase(answer.selectedOption());
            String correctOptionText = switch (question.getCorrectOption().toUpperCase()) {
                case "A" -> question.getOptionA();
                case "B" -> question.getOptionB();
                case "C" -> question.getOptionC();
                case "D" -> question.getOptionD();
                default -> "Invalid Option";
            };
            String selectedOptionText = switch (answer.selectedOption().toUpperCase()) {
                case "A" -> question.getOptionA();
                case "B" -> question.getOptionB();
                case "C" -> question.getOptionC();
                case "D" -> question.getOptionD();
                default -> "Invalid Option";
            };
            if(isCorrect){
                score++;
            }   
            QuestionResult questionResult = new QuestionResult(
                question.getId(),
                question.getQuestionText(),
                List.of(question.getOptionA(),question.getOptionB(),question.getOptionC(),question.getOptionD()),
                selectedOptionText,
                correctOptionText,
                isCorrect
            );
            questionResults.add(questionResult);
        }
        return new Result(score,questionMap.size(),questionResults);




    }
    
    

    
}
