package com.example.votify.presentation.dtos.answerDTOs;
import com.example.votify.domain.answer.Choice;
import java.util.List;

public class NewAnswerDTO {

    private String answer;

    private List<Choice> chosenAnswer;

    private Integer scaledAnswer;

    private Boolean yesNoAnswer;



    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public List<Choice> getChosenAnswer() {
        return chosenAnswer;
    }

    public void setChosenAnswer(List<Choice> chosenAnswer) {
        this.chosenAnswer = chosenAnswer;
    }

    public Integer getScaledAnswer() {
        return scaledAnswer;
    }

    public void setScaledAnswer(Integer scaledAnswer) {
        this.scaledAnswer = scaledAnswer;
    }

    public Boolean getYesNoAnswer() {
        return yesNoAnswer;
    }

    public void setYesNoAnswer(Boolean yesNoAnswer) {
        this.yesNoAnswer = yesNoAnswer;
    }

    @Override
    public String toString() {
        return "NewAnsweDTO{" +
                "answer='" + answer + '\'' +
                '}';
    }
}
