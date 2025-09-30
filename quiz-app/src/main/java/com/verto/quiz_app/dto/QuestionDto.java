package com.verto.quiz_app.dto;

public record QuestionDto(
    Long id,
    String questionText,
    String optionA,
    String optionB,
    String optionC,
    String optionD
) {
}
