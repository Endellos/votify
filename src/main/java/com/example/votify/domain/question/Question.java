package com.example.votify.domain.question;

import com.example.votify.domain.answer.Answer;
import com.example.votify.domain.project.Flow;
import jakarta.persistence.*;

import java.util.List;
import java.util.Objects;

@Entity
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public abstract class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.TABLE)
    private Long id;
    private String questionContent;
    @ManyToOne
    private Flow flow;

    @OneToOne(fetch = FetchType.LAZY)
    private Answer answer;


    public Question() {
    }

    public String getQuestionContent() {
        return questionContent;
    }

    public void setQuestionContent(String questionContent) {
        this.questionContent = questionContent;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public Flow getFlow() {
        return flow;
    }

    public void setFlow(Flow flow) {
        this.flow = flow;
    }

    public abstract void addAnswer(Answer answer);

    public abstract List<Answer> getGenericAnswers();

    public Answer getAnswer() {
        return answer;
    }

    public void setAnswer(Answer answer) {
        this.answer = answer;
    }
    public abstract String getQuestionType();
}

