package com.example.votify.domain.question;
import com.example.votify.domain.answer.Choice;
import java.util.ArrayList;

public class MultipleChoiceQuestion extends Question{
    private ArrayList<Choice> correctChoice;

    public ArrayList<Choice> getCorrectChoice() {
        return correctChoice;
    }
    public void setCorrectChoice(ArrayList<Choice> correctChoice) {
        this.correctChoice = correctChoice;
    }
    public MultipleChoiceQuestion() {
        super();
    }
}
