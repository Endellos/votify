package com.example.votify.presentation.dtos.answerDTOs;

import jakarta.validation.constraints.NotNull;

public class NewOpenAnswerDTO {
    private Long questionId;
    private String answer;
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

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    @Override
    public String toString() {
        return "OpenAnswerDTO{" +
                "answer='" + answer + '\'' +
                '}';
    }
}
