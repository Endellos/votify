package com.example.votify.domain.answer;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

/**
 * Represents a single choice answer.
 * Inherits from the abstract Answer class and includes a selected choice.
 */
@Entity
public class SingleChoiceAnswer extends Answer{

    @ManyToOne
    @JoinColumn(name = "choice_id")
    private Choice selectedChoice;



    public Choice getSelectedChoice() {
        return selectedChoice;
    }

    public void setSelectedChoice(Choice selectedChoice) {
        this.selectedChoice = selectedChoice;
    }
}