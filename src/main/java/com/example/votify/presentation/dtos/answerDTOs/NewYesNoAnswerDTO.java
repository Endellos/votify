package com.example.votify.presentation.dtos.answerDTOs;

import jakarta.validation.constraints.NotNull;

public class NewYesNoAnswerDTO {
    private Long questionId;

    private Boolean answer;
    private int isSkipped;

    public int getIsSkipped() {
        return isSkipped;
    }

    public void setIsSkipped(int isSkipped) {
        this.isSkipped = isSkipped;
    }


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
