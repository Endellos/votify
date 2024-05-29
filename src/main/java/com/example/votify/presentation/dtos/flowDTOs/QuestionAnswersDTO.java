package com.example.votify.presentation.dtos.flowDTOs;
import com.example.votify.domain.answer.Answer;
import com.example.votify.domain.question.Question;
import java.util.List;

public class QuestionAnswersDTO {
    private Question question;
    private List<Answer> answers;


    public QuestionAnswersDTO(Question question, List<Answer> answers) {
        this.question = question;
        this.answers = answers;
    }

    public Question getQuestion() {
        return question;
    }

    public void setQuestion(Question question) {
        this.question = question;
    }

    public List<Answer> getAnswers() {
        return answers;
    }

    public void setAnswers(List<Answer> answers) {
        this.answers = answers;
    }
}
