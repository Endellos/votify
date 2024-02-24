package com.example.votify.domain.answer;

import jakarta.persistence.Entity;

import java.util.List;

@Entity
public class MultipleChoiceAnswer extends Answer{
    private List<Choice> selectedChoices;

    public List<Choice> getSelectedChoices() {
        return selectedChoices;
    }

    public void setSelectedChoices(List<Choice> selectedChoices) {
        this.selectedChoices = selectedChoices;
    }
}
