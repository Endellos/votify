package com.example.votify.presentation.DTOs.QuestionDTOs;

import com.example.votify.domain.answer.Choice;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public class MultipleChoiceQuestionDTO {

    private Long id;

    @NotNull
    @Size(min = 1, max = 255)
    private String questionContent;

    List<Choice> possibleAnswerChoices;

    public MultipleChoiceQuestionDTO() {
    }

    public MultipleChoiceQuestionDTO(Long id, String questionContent, List<Choice> possibleAnswerChoices) {
        this.id = id;
        this.questionContent = questionContent;
        this.possibleAnswerChoices = possibleAnswerChoices;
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

    public List<Choice> getPossibleAnswerChoices() {
        return possibleAnswerChoices;
    }

    public void setPossibleAnswerChoices(List<Choice> possibleAnswerChoices) {
        this.possibleAnswerChoices = possibleAnswerChoices;
    }

    @Override
    public String toString() {
        return "MultipleChoiceQuestionDTO{" +
                "id=" + id +
                ", questionContent='" + questionContent + '\'' +
                ", possibleAnswerChoices=" + possibleAnswerChoices +
                '}';
    }

}
