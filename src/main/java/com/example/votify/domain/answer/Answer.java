package com.example.votify.domain.answer;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;

import java.time.LocalDateTime;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public abstract class Answer {
    @Id
    private Long id;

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
}
