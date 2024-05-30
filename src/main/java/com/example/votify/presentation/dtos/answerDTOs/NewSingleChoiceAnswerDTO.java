package com.example.votify.presentation.dtos.answerDTOs;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public class NewSingleChoiceAnswerDTO {

    private Long questionId;
    @NotNull(message = "Answer cannot be empty")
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
