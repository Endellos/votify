package com.example.votify.domain.question;

import com.example.votify.domain.answer.Answer;
import com.example.votify.domain.answer.Choice;
import com.example.votify.domain.answer.SingleChoiceAnswer;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;

import java.util.List;

/**
 * this class represents a single choice question.
 * and it manages possible choices and single choice answers.
 */
@Entity
public class SingleChoiceQuestion extends Question{


    @OneToMany(fetch = FetchType.EAGER)
    private List<Choice> possibleChoices;
    @OneToMany(fetch = FetchType.EAGER)
    private List<SingleChoiceAnswer> answers;

    public List<SingleChoiceAnswer> getAnswers() {
        return answers;
    }

    public void setAnswers(List<SingleChoiceAnswer> answers) {
        this.answers = answers;
    }

    public List<Choice> getPossibleChoices() {
        return possibleChoices;
    }

    public void setPossibleChoices(List<Choice> possibleChoices) {
        this.possibleChoices = possibleChoices;
    }

    @Override
    public void addAnswer(Answer answer) {
        SingleChoiceAnswer singleChoiceAnswer = (SingleChoiceAnswer) answer;
        if(answers == null){
            answers = List.of(singleChoiceAnswer);
        }else{
            answers.add(singleChoiceAnswer);
        }
    }

    @Override
    public List<Answer> getGenericAnswers() {
        return getAnswers().stream().map(answer -> (Answer) answer).toList();
    }

    @Override
    public String getQuestionType() {
        return "Single Choice";
    }
}
