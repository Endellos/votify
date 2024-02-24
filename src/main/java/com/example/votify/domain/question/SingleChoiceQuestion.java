package com.example.votify.domain.question;

import com.example.votify.domain.answer.MultipleChoiceAnswer;
import com.example.votify.domain.answer.SingleChoiceAnswer;
import jakarta.persistence.OneToMany;

import java.util.List;

//Choose one option
public class SingleChoiceQuestion extends Question{

    @OneToMany
    private List<SingleChoiceAnswer> answers;

    public List<SingleChoiceAnswer> getAnswers() {
        return answers;
    }

    public void setAnswers(List<SingleChoiceAnswer> answers) {
        this.answers = answers;
    }
}
