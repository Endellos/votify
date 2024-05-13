package com.example.votify.presentation.dtos.questionDTOs;

import com.example.votify.domain.answer.Choice;
import jakarta.validation.constraints.Size;

import java.util.List;

public class UpdateQuestionDTO {


    private Long id;
    @Size(min = 1, max = 255)
    private String questionContent;
    //    @NotNull
    @Size(min = 1, max = 25)
    private String questionType;

    private List<Choice> possibleAnswerChoices;

    private Long flowId;


    public UpdateQuestionDTO() {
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
}
