package be.kdg.votify.domain.question;
import be.kdg.votify.domain.answer.Answer;
import be.kdg.votify.domain.answer.Choice;
import be.kdg.votify.domain.answer.MultipleChoiceAnswer;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;

import java.util.ArrayList;
import java.util.List;

@Entity
//Choose one or more
public class MultipleChoiceQuestion extends Question{

    @OneToMany(fetch = FetchType.EAGER)
    private List<Choice> possibleChoices;

    @OneToMany(fetch = FetchType.EAGER)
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

    public List<MultipleChoiceAnswer> getAnswers() {
        return answers;
    }

    public void setAnswers(List<MultipleChoiceAnswer> answers) {
        this.answers = answers;
    }

    public void addAnswer(MultipleChoiceAnswer answer){

    }
}
