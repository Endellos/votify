package com.example.votify.presentation.dtos.flowDTOs;

// Assuming Answer class structure
public class Answer {
    private Long id;
    private String answerText;
    private Long questionId; // Assuming each answer relates back to a question

    // Constructors, getters and setters
    public Answer(Long id, String answerText, Long questionId) {
        this.id = id;
        this.answerText = answerText;
        this.questionId = questionId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAnswerText() {
        return answerText;
    }

    public void setAnswerText(String answerText) {
        this.answerText = answerText;
    }

    public Long getQuestionId() {
        return questionId;
    }

    public void setQuestionId(Long questionId) {
        this.questionId = questionId;
    }
}
