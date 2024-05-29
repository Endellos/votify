package com.example.votify.presentation.dtos.questionDTOs;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class YesNoQuestionDTO {
    private final String FLAG = "YesNo";

    private Long id;
    @NotNull
    @Size(min = 1, max = 255)
    private String questionContent;

    public YesNoQuestionDTO() {
    }

    public YesNoQuestionDTO(Long id, String questionContent) {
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

    public String getFLAG() {
        return FLAG;
    }

    @Override
    public String toString() {
        return "YesNoQuestionDTO{" +
                "id=" + id +
                ", questionContent='" + questionContent + '\'' +
                '}';
    }

}
