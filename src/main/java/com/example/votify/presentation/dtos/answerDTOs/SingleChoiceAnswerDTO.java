package com.example.votify.presentation.dtos.answerDTOs;

public class SingleChoiceAnswerDTO {

    private Long id;

    private boolean isSkipped;


    private ChoiceDTO selectedChoice;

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

    public ChoiceDTO getSelectedChoice() {
        return selectedChoice;
    }

    public void setSelectedChoice(ChoiceDTO selectedChoice) {
        this.selectedChoice = selectedChoice;
    }

    @Override
    public String toString() {
        return "SingleChoiceAnswerDTO{" +
                "answer=" + selectedChoice +
                '}';
    }
}
