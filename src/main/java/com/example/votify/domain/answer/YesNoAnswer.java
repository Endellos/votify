package com.example.votify.domain.answer;
import jakarta.persistence.Entity;

@Entity
public class YesNoAnswer extends Answer{



    private Boolean selectedChoice;

    public Boolean isSelectedChoice() {
        return selectedChoice;
    }

    public void setSelectedChoice(Boolean selectedChoice) {
        this.selectedChoice = selectedChoice;
    }
}
