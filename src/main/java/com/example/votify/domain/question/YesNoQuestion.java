package com.example.votify.domain.question;
import com.example.votify.domain.answer.Answer;
import com.example.votify.domain.answer.YesNoAnswer;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;

import java.util.List;
/** this class represents a yes and no question extends Question
 * it holds informations like the question content and it extends the super class called question
 * it has an add answer method in order to ad an answer to the question
 */

@Entity
public class YesNoQuestion extends Question{

    @OneToMany(orphanRemoval=true, fetch = FetchType.EAGER)
    private List<YesNoAnswer> answers;
    public YesNoQuestion() {
        super();
    }

    @Override
    public void addAnswer(Answer answer) {
        YesNoAnswer yesNoAnswer = (YesNoAnswer) answer;
        if(answers == null){
            answers = List.of(yesNoAnswer);
        }else{
            answers.add(yesNoAnswer);
        }
    }

    public List<YesNoAnswer> getAnswers() {
        return answers;
    }

    public void setAnswers(List<YesNoAnswer> answers) {
        this.answers = answers;
    }

    @Override
    public List<Answer> getGenericAnswers() {
        return getAnswers().stream().map(answer -> (Answer) answer).toList();
    }

    @Override
    public String getQuestionType() {
        return "Yes/No";
    }

    @Override
    public String toString() {
        return "YesNoQuestion{" +
                "answers=" + answers +
                '}';
    }
}
