package com.example.votify.presentation.dtos.answerDTOs;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public class NewYesNoAnswerDTO {
    private Long questionId;
    @NotNull(message = "Answer cannot be empty")
    private Boolean answer;



    public NewYesNoAnswerDTO(Boolean answer) {
        this.answer = answer;
    }

    public Long getQuestionId() {
        return questionId;
    }

    public void setQuestionId(Long questionId) {
        this.questionId = questionId;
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
