package com.example.votify.service;


import com.example.votify.domain.project.Project;
import com.example.votify.presentation.dtos.NewProjectDTO;

public interface ProjectService {

     Project createProject(Project project);
}
