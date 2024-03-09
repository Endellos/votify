package com.example.votify.presentation.DTOs.AnswerDTOs;

import jakarta.validation.constraints.NotNull;

import java.awt.*;

public class SingleChoiceAnswerDTO {

    @NotNull
    private Choice answer;

    public SingleChoiceAnswerDTO(Choice answer) {
        this.answer = answer;
    }

    public Choice getAnswer() {
        return answer;
    }

    public void setAnswer(Choice answer) {
        this.answer = answer;
    }

    @Override
    public String toString() {
        return "SingleChoiceAnswerDTO{" +
                "answer=" + answer +
                '}';
    }
}
