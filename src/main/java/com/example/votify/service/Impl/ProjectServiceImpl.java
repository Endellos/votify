package com.example.votify.service.Impl;
import com.example.votify.domain.project.Project;
import com.example.votify.persistance.ProjectRepository;
import com.example.votify.service.contracts.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    @Autowired
    public ProjectServiceImpl(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @Override
    public Project addNewProject() {
        return null;
    }

    @Override
    public Void deleteProjectById(Long id) {
        return null;
    }

    @Override
    public Project updateProject(Project project) {
        return null;
    }
}
