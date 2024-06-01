package com.example.votify.presentation.dtos.answerDTOs;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public class NewYesNoAnswerDTO {
    private Long questionId;
    @NotNull(message = "Answer cannot be empty")
    private boolean answer;



    public NewYesNoAnswerDTO(boolean answer) {
        this.answer = answer;
    }

    public Long getQuestionId() {
        return questionId;
    }

    public void setQuestionId(Long questionId) {
        this.questionId = questionId;
    }

    public boolean getAnswer() {
        return answer;
    }

    public void setAnswer(boolean answer) {
        this.answer = answer;
    }


    @Override
    public String toString() {
        return "YesNoAnswerDTO{" +
                "answer=" + answer +
                '}';
    }


}
