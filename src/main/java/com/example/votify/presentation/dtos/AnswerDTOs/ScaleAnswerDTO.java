package com.example.votify.presentation.DTOs.AnswerDTOs;

import jakarta.validation.constraints.NotNull;

public class ScaleAnswerDTO {

    @NotNull
    private Integer answer;

    public Integer getAnswer() {
        return answer;
    }

    public void setAnswer(Integer answer) {
        this.answer = answer;
    }

    @Override
    public String toString() {
        return "ScaleAnswerDTO{" +
                "answer=" + answer +
                '}';
    }
}
