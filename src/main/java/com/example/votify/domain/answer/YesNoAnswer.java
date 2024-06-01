package com.example.votify.domain.answer;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;


@Entity
@DiscriminatorValue("YES_NO_ANSWER")
public class YesNoAnswer extends Answer{

    private Boolean selectedChoice;

    public Boolean isSelectedChoice() {
        return selectedChoice;
    }

    public void setSelectedChoice(Boolean selectedChoice) {
        this.selectedChoice = selectedChoice;
    }

    public Boolean getSelectedChoice() {
        return selectedChoice;
    }

    @Override
    public String toString() {
        return "YesNoAnswer{" +
                "selectedChoice=" + selectedChoice +
                '}';
    }
}
