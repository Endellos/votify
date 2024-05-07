package com.example.votify.domain.question;
import com.example.votify.domain.answer.Answer;
import com.example.votify.domain.answer.Choice;
import com.example.votify.domain.answer.MultipleChoiceAnswer;
import com.example.votify.domain.answer.YesNoAnswer;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import org.hibernate.annotations.Fetch;

import java.util.ArrayList;
import java.util.List;

@Entity
//Choose one or more
public class MultipleChoiceQuestion extends Question{

    @OneToMany(fetch = jakarta.persistence.FetchType.EAGER)

    private List<Choice> possibleChoices;

    @OneToMany
    private List<MultipleChoiceAnswer> answers;

    public MultipleChoiceQuestion() {
        super();
    }


    public void addAnswer(Answer answer) {
        //cast answer to MultipleChoiceAnswer
        MultipleChoiceAnswer multipleChoiceAnswer = (MultipleChoiceAnswer) answer;
        if(answers == null){
            answers = new ArrayList<>();
        }
        answers.add(multipleChoiceAnswer);
    }

    public List<Choice> getPossibleChoices() {
        return possibleChoices;
    }

    public void setPossibleChoices(List<Choice> possibleChoices) {
        this.possibleChoices = possibleChoices;
    }

    @Override
    public List<Answer> getGenericAnswers() {
        return getAnswers().stream().map(answer -> (Answer) answer).toList();
    }

    public List<MultipleChoiceAnswer> getAnswers() {
        return answers;
    }

    public void setAnswers(List<MultipleChoiceAnswer> answers) {
        this.answers = answers;
    }

    public void addAnswer(MultipleChoiceAnswer answer){

    }
}
