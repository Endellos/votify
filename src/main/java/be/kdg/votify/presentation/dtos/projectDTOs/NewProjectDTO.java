package be.kdg.votify.presentation.dtos.projectDTOs;
import be.kdg.votify.domain.project.ProjectStatus;
import java.time.LocalDateTime;

public record NewProjectDTO(

        String name,
        String description,
        LocalDateTime deadline,
        ProjectStatus projectStatus
) {

}
