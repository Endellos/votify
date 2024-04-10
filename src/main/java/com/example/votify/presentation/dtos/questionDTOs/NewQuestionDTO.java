package com.example.votify.presentation.dtos.questionDTOs;

import jakarta.validation.constraints.Size;

import java.util.List;

public class NewQuestionDTO {

    @Size(min = 1, max = 255)
    private String questionContent;
    //    @NotNull
    @Size(min = 1, max = 25)
    private String questionType;

    private List<String> possibleAnswerChoices;



    // question can have a list of choices if it is going
    // to be a multiple choice question
    // these choices are not possible answers
    // they are the possible choices that the user can choose from
    // this is a way to populate the dto from the ui with the possible choices
    // this list is nullable in case the question is not multiple choice question

    public NewQuestionDTO() {
    }

    public NewQuestionDTO(String questionContent, String questionType, List<String> possibleAnswerChoices) {
        this.questionContent = questionContent;
        this.questionType = questionType;
        this.possibleAnswerChoices = possibleAnswerChoices;
    }

    public String getQuestionContent() {
        return questionContent;
    }

    public void setQuestionContent(String questionContent) {
        this.questionContent = questionContent;
    }


    public String getQuestionType() {
        return questionType;
    }

    public void setQuestionType(String questionType) {
        this.questionType = questionType;
    }

    public List<String> getPossibleAnswerChoices() {
        return possibleAnswerChoices;
    }

    public void setPossibleAnswerChoices(List<String> possibleAnswerChoices) {
        this.possibleAnswerChoices = possibleAnswerChoices;
    }
}