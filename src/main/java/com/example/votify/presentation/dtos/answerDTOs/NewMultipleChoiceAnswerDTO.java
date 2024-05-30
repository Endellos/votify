package com.example.votify.presentation.dtos.answerDTOs;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public class NewMultipleChoiceAnswerDTO {

    private Long questionId;

    @NotEmpty(message = "Selected choices cannot be empty")
    private List<Long> selectedChoicesIds;


    public Long getQuestionId() {
        return questionId;
    }

    public void setQuestionId(Long questionId) {
        this.questionId = questionId;
    }

    public List<Long> getSelectedChoicesIds() {
        return selectedChoicesIds;
    }

    public void setSelectedChoicesIds(List<Long> selectedChoicesIds) {
        this.selectedChoicesIds = selectedChoicesIds;
    }

    @Override
    public String toString() {
        return "NewMultipleChoiceAnswerDTO{" +
                "questionId=" + questionId +
                ", selectedChoicesIds=" + selectedChoicesIds +

                '}';
    }
}
