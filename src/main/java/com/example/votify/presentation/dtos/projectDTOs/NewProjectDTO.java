package com.example.votify.presentation.dtos.projectDTOs;



import java.time.LocalDateTime;

public record NewProjectDTO(

        String name,
        String description,
        LocalDateTime deadline

) {

}
