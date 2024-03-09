package com.example.votify.service;

import com.example.votify.domain.project.Project;
import com.example.votify.domain.project.ProjectStatus;
import com.example.votify.persistance.ProjectRepository;
import com.example.votify.presentation.dtos.NewProjectDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.method.P;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ProjectDefaultService implements ProjectService{

    private final ProjectRepository projectRepository;
    private Logger logger = LoggerFactory.getLogger(this.getClass());

    public ProjectDefaultService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @Override
    public Project createProject(Project project) {
       return projectRepository.save( project);
    }
}
