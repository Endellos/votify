package com.example.votify.service.impl;

import com.example.votify.domain.project.Project;
import com.example.votify.domain.project.Subtheme;
import com.example.votify.persistance.SubthemeRepository;
import com.example.votify.service.contracts.ProjectService;
import com.example.votify.service.contracts.SubthemeService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class SubthemeServiceImpl implements SubthemeService {
    private final SubthemeRepository subthemeRepository;
    private final ProjectService projectService;

    public SubthemeServiceImpl(SubthemeRepository subthemeRepository, ProjectService projectService) {
        this.subthemeRepository = subthemeRepository;
        this.projectService = projectService;
    }
    @Override
    @Transactional
    public Subtheme add(String title, String description, int id) {
        Subtheme subtheme = new Subtheme();
        Project project = projectService.getProjectById((long) id);
        subtheme.setName(title);
        subtheme.setDescription(description);
        subtheme.setProject(project);
        Objects.requireNonNull(project).addSubtheme(subtheme);
        subthemeRepository.save(subtheme);
        projectService.updateProject(project);
        return subtheme;
    }


    @Override
    public Subtheme getByNameAndProjectId(String subtheme, int projectId) {
        return subthemeRepository.findByProjectIdAndName(projectId, subtheme);
    }


    @Override
    public List<Subtheme> getSubtheme(Long projectId) {
        return projectService.getSubthemesById(projectId);
    }

    @Override
    public Subtheme updateSubtheme(Subtheme subtheme) {
        return subthemeRepository.save(subtheme);
    }

    @Override
    public List<Subtheme> getSubthemeAndFlows(Long projectId) {
        return null;
    }
}
