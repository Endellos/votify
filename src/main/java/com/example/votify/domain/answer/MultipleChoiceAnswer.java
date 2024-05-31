package com.example.votify.domain.answer;

import com.example.votify.domain.question.MultipleChoiceQuestion;
import jakarta.persistence.*;

import java.util.List;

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
