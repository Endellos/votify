package com.example.votify.domain.answer;

import com.example.votify.domain.question.SingleChoiceQuestion;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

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
