package com.example.votify.domain.answer;

import jakarta.persistence.*;

import java.util.List;

/**
 * Represents a multiple choice answer with selected choices.
 * Inherits from the abstract Answer class and is mapped to a database table with a discriminator value.
 */
@Entity
@DiscriminatorValue("MULTIPLE_CHOICE")
public class MultipleChoiceAnswer extends Answer{


    @ManyToMany(fetch = FetchType.EAGER)
    private List<Choice> selectedChoices;


    public List<Choice> getSelectedChoices() {
        return selectedChoices;
    }

    public void setSelectedChoices(List<Choice> selectedChoices) {
        this.selectedChoices = selectedChoices;
    }

    @Override
    public String toString() {
        return "MultipleChoiceAnswer{" +
                "selectedChoices=" + selectedChoices +
                '}';
    }
}
