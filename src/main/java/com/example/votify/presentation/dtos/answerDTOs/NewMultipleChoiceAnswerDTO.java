package com.example.votify.presentation.dtos.answerDTOs;

import java.util.List;

public class NewMultipleChoiceAnswerDTO {

    private Long questionId;

    private List<Long> selectedChoicesIds;
    private int isSkipped;

    public int getIsSkipped() {
        return isSkipped;
    }

    public void setIsSkipped(int isSkipped) {
        this.isSkipped = isSkipped;
    }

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
                ", isSkipped=" + isSkipped +
                '}';
    }
}
