package com.example.votify.presentation.dtos.questionDTOs;

import com.example.votify.domain.answer.Choice;
import jakarta.validation.constraints.Size;

import java.util.List;

public class NewQuestionDTO {

    @Size(min = 1, max = 255)
    private String questionContent;
    //    @NotNull
    @Size(min = 1, max = 25)
    private String questionType;

    private List<Choice> possibleAnswerChoices;

    private Long flowId;


    // question can have a list of choices if it is going
    // to be a multiple choice question
    // these choices are not possible answers
    // they are the possible choices that the user can choose from
    // this is a way to populate the dto from the ui with the possible choices
    // this list is nullable in case the question is not multiple choice question

    public NewQuestionDTO() {
    }

    public NewQuestionDTO(String questionContent, String questionType, List<Choice> possibleAnswerChoices, Long flowId) {
        this.questionContent = questionContent;
        this.questionType = questionType;
        this.possibleAnswerChoices = possibleAnswerChoices;
        this.flowId = flowId;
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

    public List<Choice> getPossibleAnswerChoices() {
        return possibleAnswerChoices;
    }

    public void setPossibleAnswerChoices(List<Choice> possibleAnswerChoices) {
        this.possibleAnswerChoices = possibleAnswerChoices;
    }

    public Long getFlowId() {
        return flowId;
    }

    public void setFlowId(Long flowId) {
        this.flowId = flowId;
    }

    @Override
    public String toString() {
        return "NewQuestionDTO{" +
                "questionContent='" + questionContent + '\'' +
                ", questionType='" + questionType + '\'' +
                ", possibleAnswerChoices=" + possibleAnswerChoices +
                ", flowId=" + flowId +
                '}';
    }
}