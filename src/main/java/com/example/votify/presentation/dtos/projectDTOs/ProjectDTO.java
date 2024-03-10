package com.example.votify.presentation.dtos.projectDTOs;

import com.example.votify.domain.project.ProjectStatus;

import java.time.LocalDateTime;

public record ProjectDTO(

        String name,
        String description,
        LocalDateTime startDate,
        LocalDateTime deadline,
        ProjectStatus projectStatus) {
}
