package com.example.votify.presentation.dtos.answerDTOs;

public class YesNoAnswerDTO {

    private Long id;

    private boolean isSkipped;


    private Boolean selectedChoice;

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


    public Boolean getSelectedChoice() {
        return selectedChoice;
    }

    public void setSelectedChoice(Boolean selectedChoice) {
        this.selectedChoice = selectedChoice;
    }
}
