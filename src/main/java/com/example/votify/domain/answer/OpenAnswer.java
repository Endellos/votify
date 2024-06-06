package com.example.votify.domain.answer;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
/**
 * this class an open-ended answer with a text response.
 * Inherits from the abstract Answer class and is mapped to a database table with a discriminator value.
 */
@Entity
@DiscriminatorValue("OPEN_ANSWER")
public class OpenAnswer extends Answer{



    private String textAnswer;

    public String getTextAnswer() {
        return textAnswer;
    }

    public void setTextAnswer(String textAnswer) {
        this.textAnswer = textAnswer;
    }
}
