package com.example.votify.presentation.dtos.answerDTOs;

import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public class NewSingleChoiceAnswerDTO {

    private Long questionId;
    @NotEmpty(message = "Answer cannot be empty")
    private Long selectedChoicesId;



    public Long getQuestionId() {
        return questionId;
    }

    public void setQuestionId(Long questionId) {
        this.questionId = questionId;
    }

    public Long getSelectedChoicesId() {
        return selectedChoicesId;
    }

    public void setSelectedChoicesId(Long selectedChoicesId) {
        this.selectedChoicesId = selectedChoicesId;
    }
}
