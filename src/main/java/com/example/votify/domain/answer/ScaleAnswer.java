package com.example.votify.domain.answer;
import jakarta.persistence.Entity;

@Entity
public class ScaleAnswer extends Answer{


    private Integer answerValue;


    public Integer getAnswerValue() {
        return answerValue;
    }

    public void setAnswerValue(Integer answerValue) {
        this.answerValue = answerValue;
    }
}
