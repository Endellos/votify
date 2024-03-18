package com.example.votify.presentation.dtos.questionDTOs;

import com.example.votify.domain.answer.Choice;

import java.util.List;

public class SingleChoiceQuestionDTO {

    private Long id;
    private String questionContent;
    private List<Choice> possibleChoices;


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

    public List<Choice> getPossibleChoices() {
        return possibleChoices;
    }

    public void setPossibleChoices(List<Choice> possibleChoices) {
        this.possibleChoices = possibleChoices;
    }

    @Override
    public String toString() {
        return "SingleChoiceQuestionDTO{" +
                "id=" + id +
                ", questionContent='" + questionContent + '\'' +
                '}';
    }

}
