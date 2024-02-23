package com.example.votify.domain.question;
import com.example.votify.domain.answer.Answer;
import com.example.votify.domain.project.QuestionForm;
import jakarta.persistence.*;
import java.util.Objects;
@Entity
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String questionContent;
    @OneToOne
    private Answer answer;
    @ManyToOne
    private QuestionForm questionForm;
    public Question() {
    }
    public Question(String questionContent, Answer answer, QuestionForm questionForm) {
        this.questionContent = questionContent;
        this.answer = answer;
        this.questionForm = questionForm;
    }
    public String getQuestionContent() {
        return questionContent;
    }

    public void setQuestionContent(String questionContent) {
        this.questionContent = questionContent;
    }

    public Answer getAnswer() {
        return answer;
    }

    public void setAnswer(Answer answer) {
        this.answer = answer;
    }

    public QuestionForm getQuestionForm() {
        return questionForm;
    }

    public void setQuestionForm(QuestionForm questionForm) {
        this.questionForm = questionForm;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Question question)) return false;
        return Objects.equals(getId(), question.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }

    @Override
    public String toString() {
        return "Question{" +
                "id=" + id +
                ", questionContent='" + questionContent + '\'' +
                ", answer=" + answer +
                ", questionForm=" + questionForm +
                '}';
    }
}

