package com.example.votify.presentation.dtos.answerDTOs;

import java.util.List;

public class MultipleChoiceAnswerDTO {

    private Long id;

    private boolean isSkipped;


    private List<ChoiceDTO> selectedChoices;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public boolean isSkipped() {
        return isSkipped;
    }

    public void setSkipped(boolean skipped) {
        isSkipped = skipped;
    }

    public List<ChoiceDTO> getSelectedChoices() {
        return selectedChoices;
    }

    public void setSelectedChoices(List<ChoiceDTO> selectedChoices) {
        this.selectedChoices = selectedChoices;
    }
}
