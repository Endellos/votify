package com.example.votify.service.impl;


import com.example.votify.domain.project.Project;
import com.example.votify.domain.project.Subtheme;
import com.example.votify.exceptions.ProjectNotFoundException;
import com.example.votify.persistance.ProjectRepository;
import com.example.votify.service.contracts.ProjectService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;


    public ProjectServiceImpl(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @Override
    public Project createNewProject(Project project) {
        return projectRepository.save(project);
    }

    @Override
    public Project getProjectByName(String title) {
        return projectRepository.findByName(title).orElse(null);
    }

    @Override
    public Project findById(Long id) {
        return projectRepository.findById(id).orElse(null);
    }


}
