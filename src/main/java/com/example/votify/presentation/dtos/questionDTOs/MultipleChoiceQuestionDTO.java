package com.example.votify.presentation.dtos.questionDTOs;

import com.example.votify.domain.answer.Choice;
import com.example.votify.presentation.dtos.answerDTOs.ChoiceDTO;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public class MultipleChoiceQuestionDTO {
    private final String FLAG = "Multiple Choice";
    private Long id;

    @NotNull
    @Size(min = 1, max = 255)
    private String questionContent;

    private List<ChoiceDTO> possibleChoices;





    public MultipleChoiceQuestionDTO() {
    }

    public MultipleChoiceQuestionDTO(Long id, String questionContent, List<ChoiceDTO> possibleChoices) {
        this.id = id;
        this.questionContent = questionContent;
        this.possibleChoices = possibleChoices;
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

    public void setPossibleChoices(List<ChoiceDTO> possibleAnswerChoices) {
        this.possibleChoices = possibleAnswerChoices;
    }

    public String getFlag() {
        return FLAG;
    }

    @Override
    public String toString() {
        return "MultipleChoiceQuestionDTO{" +
                "id=" + id +
                ", questionContent='" + questionContent + '\'' +
                ", possibleChoices=" + possibleChoices +
                '}';
    }

}
