package com.example.votify.domain.answer;
import com.example.votify.domain.question.YesNoQuestion;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;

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
}
