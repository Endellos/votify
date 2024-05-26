package com.example.votify.presentation.dtos.answerDTOs;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public class NewScaleAnswerDTO {

    private Long questionId;
    @NotNull(message = "Answer cannot be empty")
    private Integer answer;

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
