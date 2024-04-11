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
public class ProjectDefaultService implements ProjectService {

    private final ProjectRepository projectRepository;


    public ProjectDefaultService(ProjectRepository projectRepository) {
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
        return projectRepository.save(project);
    }

    @Override
    public Project getProjectById(Long id) {
        Optional<Project> projectOptional = projectRepository.findById(id);
        return projectOptional.orElseThrow(() -> new ProjectNotFoundException("Project not found with id: " + id));
    }


    @Override
    public List<Project> getAllProjects() {
        return null;
    }

    @Override
    public Project getProjectByName(String title) {
        return projectRepository.findByName(title).orElse(null);
    }

    @Override
    public List<Subtheme> getSubthemesById(Long projectId) {
        return projectRepository.getSubthemesByProjectId(projectId).orElse(null);
    }


}
