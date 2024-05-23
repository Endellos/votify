package com.example.votify.presentation.dtos.answerDTOs;

import java.util.List;

public class NewSingleChoiceAnswerDTO {

    private Long questionId;

    private Long selectedChoicesId;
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

    public Long getSelectedChoicesId() {
        return selectedChoicesId;
    }

    public void setSelectedChoicesId(Long selectedChoicesId) {
        this.selectedChoicesId = selectedChoicesId;
    }
}
