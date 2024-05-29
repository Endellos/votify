package com.example.votify.domain.answer;
import com.example.votify.domain.question.ScaleQuestion;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;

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
