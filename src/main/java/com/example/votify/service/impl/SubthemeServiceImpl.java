package com.example.votify.service.impl;

import com.example.votify.domain.project.Project;
import com.example.votify.domain.project.Subtheme;
import com.example.votify.exceptions.ProjectNotFoundException;
import com.example.votify.exceptions.SubthemeNotFoundException;
import com.example.votify.persistance.ProjectRepository;
import com.example.votify.persistance.SubthemeRepository;
import com.example.votify.service.contracts.SubthemeService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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
    public Subtheme getByNameAndProjectId(String subtheme, Long projectId) {
        return subthemeRepository.findByProjectIdAndName(projectId, subtheme);
    }


    @Override
    public List<Subtheme> getSubtheme(Long projectId) {
        return projectRepository.getSubthemesByProjectId(projectId).orElse(null);
    }

    @Override
    public Subtheme getSubthemeById(Long subthemeId) {
        return subthemeRepository.findById(subthemeId).orElseThrow(() -> new SubthemeNotFoundException("Subtheme Not Found"));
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
