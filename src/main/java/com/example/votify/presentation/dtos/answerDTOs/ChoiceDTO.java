package com.example.votify.presentation.dtos.answerDTOs;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ChoiceDTO {

    private Long id;
    @NotNull
    @Size(min = 1, max = 100)
    private String value;

    public ChoiceDTO() {
    }

    public ChoiceDTO(Long id, String value) {
        this.id = id;
        this.value = value;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "ChoiceDTO{" +
                "id=" + id +
                ", choice='" + value + '\'' +
                '}';
    }
}
