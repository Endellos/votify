package com.example.votify.presentation.dtos.answerDTOs;

import jakarta.validation.constraints.NotNull;

public class YesNoAnswerDTO {

    @NotNull
    private Boolean answer;

    public YesNoAnswerDTO() {
    }

    public YesNoAnswerDTO(Boolean answer) {
        this.answer = answer;
    }

    public Boolean getAnswer() {
        return answer;
    }

    public void setAnswer(Boolean answer) {
        this.answer = answer;
    }


    @Override
    public String toString() {
        return "YesNoAnswerDTO{" +
                "answer=" + answer +
                '}';
    }


}
