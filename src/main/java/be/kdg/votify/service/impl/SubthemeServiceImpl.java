package be.kdg.votify.service.impl;

import be.kdg.votify.exceptions.ProjectNotFoundException;
import be.kdg.votify.persistance.ProjectRepository;
import be.kdg.votify.persistance.SubthemeRepository;
import be.kdg.votify.service.contracts.SubthemeService;
import be.kdg.votify.domain.project.Project;
import be.kdg.votify.domain.project.Subtheme;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubthemeServiceImpl implements SubthemeService {
    private final SubthemeRepository subthemeRepository;
   private final ProjectRepository projectRepository;

    public SubthemeServiceImpl(SubthemeRepository subthemeRepository, ProjectRepository projectRepository) {
        this.subthemeRepository = subthemeRepository;
        this.projectRepository = projectRepository;
    }
    @Override
    public Subtheme add(String title, String description, Long id) {
        Subtheme subtheme = new Subtheme();
        Project project = projectRepository.findById(id).orElseThrow(() -> new ProjectNotFoundException("Project not found with id: " + id));
        subtheme.setName(title);
        subtheme.setDescription(description);
        subtheme.setProject(project);
        subtheme.setProject(project);
        return subthemeRepository.save(subtheme);
    }


    @Override
    public Subtheme getByNameAndProjectId(String subtheme, int projectId) {
        return subthemeRepository.findByProjectIdAndName(projectId, subtheme);
    }


    @Override
    public List<Subtheme> getSubtheme(Long projectId) {
        return projectRepository.getSubthemesByProjectId(projectId).orElse(null);
    }

    @Override
    public Subtheme updateSubtheme(Subtheme subtheme) {
        return subthemeRepository.save(subtheme);
    }

    @Override
    public List<Subtheme> getSubthemeAndFlows(Long projectId) {
        return subthemeRepository.findByProjectIdWithFlows(projectId);
    }
}
