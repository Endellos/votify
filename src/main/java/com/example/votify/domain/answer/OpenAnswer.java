package com.example.votify.domain.answer;
import jakarta.persistence.Entity;

@Entity
public class OpenAnswer extends Answer{



    private String textAnswer;

    public String getTextAnswer() {
        return textAnswer;
    }

    public void setTextAnswer(String textAnswer) {
        this.textAnswer = textAnswer;
    }
}
