package com.example.votify.domain.answer;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;

import java.util.List;

@Entity
public class MultipleChoiceAnswer extends Answer{


    @ManyToMany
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
