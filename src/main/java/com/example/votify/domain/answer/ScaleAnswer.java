package com.example.votify.domain.answer;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

/**
 * this answer class an answer that uses a scale (e.g., 1 to 5).
 * Inherits from the abstract Answer class and is mapped to a database table with a discriminator value.
 */
@Entity
@DiscriminatorValue("SCALE_ANSWER")
public class ScaleAnswer extends Answer{


    private Integer answerValue;


    public Integer getAnswerValue() {
        return answerValue;
    }

    public void setAnswerValue(Integer answerValue) {
        this.answerValue = answerValue;
    }
}
