package com.example.votify.domain.answer;

import jakarta.persistence.Entity;

@Entity
public class YesNoAnswer extends Answer{

    private boolean selectedChoice;

    public boolean isSelectedChoice() {
        return selectedChoice;
    }

    public void setSelectedChoice(boolean selectedChoice) {
        this.selectedChoice = selectedChoice;
    }
}
