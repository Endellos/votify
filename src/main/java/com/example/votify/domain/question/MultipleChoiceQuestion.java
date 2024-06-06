package com.example.votify.domain.question;
import com.example.votify.domain.answer.Answer;
import com.example.votify.domain.answer.Choice;
import com.example.votify.domain.answer.MultipleChoiceAnswer;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;
/**
 * this is the multiple choice question.
 * it manages possible choices to the multiple choice questions ,and multiple choice answers.
 */
@Entity
public class MultipleChoiceQuestion extends Question{

    @OneToMany(fetch = FetchType.EAGER, orphanRemoval = true)
    private List<Choice> possibleChoices;

    @OneToMany(fetch = FetchType.EAGER, orphanRemoval = true)
    private List<MultipleChoiceAnswer> answers = new ArrayList<>();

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

    @Override
    public String getQuestionType() {
        return "Multiple Choice";
    }

    public List<MultipleChoiceAnswer> getAnswers() {
        return answers;
    }

    public void setAnswers(List<MultipleChoiceAnswer> answers) {
        this.answers = answers;
    }

    @Override
    public String toString() {
        return "MultipleChoiceQuestion{" +
                "possibleChoices=" + possibleChoices +
                ", answers=" + answers +
                '}';
    }
}
