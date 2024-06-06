package com.example.votify.domain.question;
import com.example.votify.domain.answer.Answer;
import com.example.votify.domain.answer.OpenAnswer;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import java.util.List;

/**
 * this is an Open question class to create an object of  an open question.
 * it manages a list of open answers.
 */
@Entity
public class OpenQuestion extends Question{

    @OneToMany(fetch = FetchType.EAGER)
    private List<OpenAnswer> answers;

    public List<OpenAnswer> getAnswers() {
        return answers;
    }

    public void setAnswers(List<OpenAnswer> answers) {
        this.answers = answers;
    }

    @Override
    public void addAnswer(Answer answer) {
        OpenAnswer openAnswer = (OpenAnswer) answer;
        if(answers == null){
            answers = List.of(openAnswer);
        }else{
            answers.add(openAnswer);
        }
    }

    @Override
    public List<Answer> getGenericAnswers() {
        return getAnswers().stream().map(answer -> (Answer) answer).toList();
    }

    @Override
    public String getQuestionType() {
        return "Open";
    }
}
