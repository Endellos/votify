package com.example.votify.domain.answer;
import com.example.votify.domain.question.Question;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Abstract class representing an answer to a question.
 * Mapped to a single database table with a discriminator column.
 * Includes fields for ID, associated question, answer time, and skip flag.
 */
@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "dtype", discriminatorType = DiscriminatorType.STRING)
public abstract class Answer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)

    private Long id;
    @ManyToOne
    private Question question;

    private LocalDateTime answerDateTime;

    private boolean isSkipped;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getAnswerDateTime() {
        return answerDateTime;
    }

    public void setAnswerDateTime(LocalDateTime answerDateTime) {
        this.answerDateTime = answerDateTime;
    }

    public boolean isSkipped() {
        return isSkipped;
    }

    public void setSkipped(boolean skipped) {
        isSkipped = skipped;
    }

    public Question getQuestion() {
        return question;
    }

    public void setQuestion(Question question) {
        this.question = question;
    }
}
