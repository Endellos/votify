package com.example.votify.presentation.DTOs.QuestionDTOs;

public class SingleChoiceQuestionDTO {

    private Long id;
    private String questionContent;

    public SingleChoiceQuestionDTO() {
    }

    public SingleChoiceQuestionDTO(Long id, String questionContent) {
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
        return "SingleChoiceQuestionDTO{" +
                "id=" + id +
                ", questionContent='" + questionContent + '\'' +
                '}';
    }

}
