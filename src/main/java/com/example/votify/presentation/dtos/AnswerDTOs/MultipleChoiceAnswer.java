package com.example.votify.presentation.DTOs.AnswerDTOs;
import com.example.votify.domain.answer.Choice;
import jakarta.validation.constraints.NotNull;

public class MultipleChoiceAnswer {

    @NotNull
    private Choice chosenAnswer;

    public Choice getChosenAnswer() {
        return chosenAnswer;
    }

    public void setChosenAnswer(Choice chosenAnswer) {
        this.chosenAnswer = chosenAnswer;
    }

    @Override
    public String toString() {
        return "MultipleChoiceAnswer{" +
                "chosenAnswer=" + chosenAnswer +
                '}';
    }
}