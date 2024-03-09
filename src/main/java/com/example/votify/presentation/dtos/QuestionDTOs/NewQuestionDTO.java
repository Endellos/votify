package com.example.votify.presentation.DTOs.QuestionDTOs;
import com.example.votify.domain.answer.Choice;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;

public class NewQuestionDTO {
    private Long id;
    @NotNull
    @Size(min = 1, max = 255)
    private String questionContent;
    @NotNull
    @Size(min = 1, max = 25)
    private String questionType;
    private List<Choice> possibleAnswerChoices;
    // question can have a list of choices if it is going
    // to be a multiple choice question
    // these choices are not possible answers
    // they are the possible choices that the user can choose from
    // this is a way to populate the dto from the ui with the possible choices
    // this list is nullable in case the question is not multiple choice question

    public NewQuestionDTO() {
    }

    public NewQuestionDTO(Long id, String questionContent, String questionType, List<Choice> possibleAnswerChoices) {
        this.id = id;
        this.questionContent = questionContent;
        this.questionType = questionType;
        this.possibleAnswerChoices = possibleAnswerChoices;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public String getQuestionContent() {
        return questionContent;
    }

    public void setQuestionContent(String questionContent) {
        this.questionContent = questionContent;
    }


    public String getQuestionType() {
        return questionType;
    }

    public void setQuestionType(String questionType) {
        this.questionType = questionType;
    }

    public List<Choice> getPossibleAnswerChoices() {
        return possibleAnswerChoices;
    }

    public void setPossibleAnswerChoices(List<Choice> possibleAnswerChoices) {
        this.possibleAnswerChoices = possibleAnswerChoices;
    }

    @Override
    public String toString() {
        return "NewQuestionDTO{" +
                "id=" + id +
                ", questionContent='" + questionContent + '\'' +
                '}';
    }
}