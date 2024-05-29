package com.example.votify.service.impl;


import com.example.votify.exceptions.ProjectNotFoundException;
import com.example.votify.persistance.ProjectRepository;
import com.example.votify.service.contracts.ProjectService;
import com.example.votify.domain.project.Project;
import com.example.votify.domain.project.Subtheme;
import com.example.votify.domain.user.Organization;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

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
        final Project project = projectRepository.findById(id).orElseThrow(() -> new ProjectNotFoundException("Project not found"));
        projectRepository.deleteById(project.getId());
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
    public List<Project> getAllProjects(Organization organizationById) {
        return projectRepository.findAllByOrganizationId(organizationById.getId()).orElse(null);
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
