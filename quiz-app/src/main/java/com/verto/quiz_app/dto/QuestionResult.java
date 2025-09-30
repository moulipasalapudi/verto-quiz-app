package com.verto.quiz_app.dto;

import java.util.List;

public record QuestionResult (
    Long questionId,
    String questionText,
    List<String> options,
    String selectedOption,
    String correctOption,
    boolean isCorrect
){}
