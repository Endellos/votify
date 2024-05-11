package be.kdg.votify.presentation.dtos.subthemeDTOs;

import jakarta.validation.constraints.NotNull;

public record AddSubthemeDTO(
        @NotNull
        String title,
        @NotNull
        String description) {
}
