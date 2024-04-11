package com.example.votify.service.impl;


import com.example.votify.domain.project.Project;
import com.example.votify.persistance.ProjectRepository;
import com.example.votify.service.contracts.ProjectService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;


    public ProjectServiceImpl(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public Project createNewProject(Project project) {
       return projectRepository.save(project);
    }


    @Override
    public void deleteProjectById(Long id) {

    }

    @Override
    public Project updateProject(Project project) {
        return null;
    }

    @Override
    public Project getProjectById(Long id) {
        return null;
    }

    @Override
    public List<Project> getAllProjects() {
        return null;
    }

    @Override
    public Project getProjectByName(String title) {
        return projectRepository.findByName(title).orElse(null);
    }
}
