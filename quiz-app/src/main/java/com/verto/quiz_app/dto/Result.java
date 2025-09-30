package com.verto.quiz_app.dto;

import java.util.List;

public record Result(
    int score,
    int total,
    List<QuestionResult> questionResults
    

 
) { }
