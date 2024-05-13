package com.example.votify.presentation.dtos.projectDTOs;
import com.example.votify.domain.project.ProjectStatus;
import java.time.LocalDateTime;

public record NewProjectDTO(

        String name,
        String description,
        LocalDateTime deadline,
        ProjectStatus projectStatus
) {

}
