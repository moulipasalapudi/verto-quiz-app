package com.verto.quiz_app.dto;

public record Answer(
    Long questionId,
    String selectedOption
) {}
