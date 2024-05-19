package com.example.votify.domain.answer;

import com.example.votify.domain.question.SingleChoiceQuestion;
import jakarta.persistence.*;

@Entity
@DiscriminatorValue("SINGLE_CHOICE_ANSWER")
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
