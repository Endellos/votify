package com.example.votify.presentation.dtos.answerDTOs;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public class NewOpenAnswerDTO {
    private Long questionId;

    @NotEmpty(message = "Answer cannot be empty")
    private String answer;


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
