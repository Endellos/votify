package com.example.votify.domain.question;

import com.example.votify.domain.answer.MultipleChoiceAnswer;
import com.example.votify.domain.answer.OpenAnswer;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;

import java.util.List;

@Entity
public class OpenQuestion extends Question{

    @OneToMany
    private List<OpenAnswer> answers;

    public List<OpenAnswer> getAnswers() {
        return answers;
    }

    public void setAnswers(List<OpenAnswer> answers) {
        this.answers = answers;
    }
}
