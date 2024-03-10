package com.example.votify.presentation.DTOs.QuestionDTOs;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class OpenQuestionDTO {
    private Long id;

    @NotNull
    @Size(min = 1, max = 255)
    private String questionContent;

    public OpenQuestionDTO(Long id, String questionContent) {
        this.id = id;
        this.questionContent = questionContent;
    }

    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getQuestionContent() {
        return questionContent;
    }

    public void setQuestionContent(String questionContent) {
        this.questionContent = questionContent;
    }


    @Override
    public String toString() {
        return "OpenQuestionDTO{" +
                "id=" + id +
                ", questionContent='" + questionContent + '\'' +
                '}';
    }
}
