package com.example.votify.presentation.DTOs.AnswerDTOs;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ChoiceDTO {

    private Long id;
    @NotNull
    @Size(min = 1, max = 100)
    private String choice;

    public ChoiceDTO() {
    }

    public ChoiceDTO(Long id, String choice) {
        this.id = id;
        this.choice = choice;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getChoice() {
        return choice;
    }

    public void setChoice(String choice) {
        this.choice = choice;
    }

    @Override
    public String toString() {
        return "ChoiceDTO{" +
                "id=" + id +
                ", choice='" + choice + '\'' +
                '}';
    }
}
