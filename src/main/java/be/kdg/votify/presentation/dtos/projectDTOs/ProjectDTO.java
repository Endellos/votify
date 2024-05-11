package be.kdg.votify.presentation.dtos.projectDTOs;

import be.kdg.votify.domain.project.ProjectStatus;

import java.time.LocalDateTime;

public record ProjectDTO(

        String name,
        String description,
        LocalDateTime startDate,
        LocalDateTime deadline,
        ProjectStatus projectStatus) {
}
