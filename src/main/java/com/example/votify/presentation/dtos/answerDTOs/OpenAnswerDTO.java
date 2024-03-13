package com.example.votify.presentation.dtos.answerDTOs;

import jakarta.validation.constraints.NotNull;

public class OpenAnswerDTO {
    @NotNull
    private String answer;

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    @Override
    public String toString() {
        return "OpenAnswerDTO{" +
                "answer='" + answer + '\'' +
                '}';
    }
}
