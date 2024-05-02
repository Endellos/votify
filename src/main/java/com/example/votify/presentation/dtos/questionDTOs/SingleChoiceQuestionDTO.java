package com.example.votify.presentation.dtos.questionDTOs;

import com.example.votify.domain.answer.Choice;
import com.example.votify.presentation.dtos.answerDTOs.ChoiceDTO;

import java.util.List;

public class SingleChoiceQuestionDTO {
    private final String FLAG = "Single Choice";
    private Long id;
    private String questionContent;
    private List<ChoiceDTO> possibleChoices;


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

    public List<ChoiceDTO> getPossibleChoices() {
        return possibleChoices;
    }

    public void setPossibleChoices(List<ChoiceDTO> possibleChoices) {
        this.possibleChoices = possibleChoices;
    }

    public String getFLAG() {
        return FLAG;
    }

    @Override
    public String toString() {
        return "SingleChoiceQuestionDTO{" +
                "id=" + id +
                ", questionContent='" + questionContent + '\'' +
                '}';
    }

}
