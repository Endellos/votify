package com.example.votify.domain.answer;
import com.example.votify.domain.question.ScaleQuestion;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;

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
