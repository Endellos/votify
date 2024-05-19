package com.example.votify.domain.question;

import com.example.votify.domain.answer.Answer;
import com.example.votify.domain.project.Flow;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public abstract class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.TABLE)
    private Long id;
    private String questionContent;
    @ManyToOne
    private Flow flow;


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

    @Override
    public String toString() {
        return "Question{" +
                "id=" + id +
                ", questionContent='" + questionContent + '\'' +
                ", flow=" + flow +
                '}';
    }
}

