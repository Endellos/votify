package com.example.votify.presentation.dtos.answerDTOs;

import jakarta.validation.constraints.NotNull;

public class NewScaleAnswerDTO {

    private Long questionId;

    private Integer answer;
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

    public Integer getAnswer() {
        return answer;
    }

    public void setAnswer(Integer answer) {
        this.answer = answer;
    }

    @Override
    public String toString() {
        return "ScaleAnswerDTO{" +
                "answer=" + answer +
                '}';
    }
}
