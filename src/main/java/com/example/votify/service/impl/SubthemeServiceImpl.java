package com.example.votify.service.impl;

import com.example.votify.domain.project.Project;
import com.example.votify.domain.project.Subtheme;
import com.example.votify.persistance.SubthemeRepository;
import com.example.votify.service.contracts.ProjectService;
import com.example.votify.service.contracts.SubthemeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubthemeServiceImpl implements SubthemeService {
    private final SubthemeRepository subthemeRepository;
    private final ProjectService projectService;

    public SubthemeServiceImpl(SubthemeRepository subthemeRepository, ProjectService projectService) {
        this.subthemeRepository = subthemeRepository;
        this.projectService = projectService;
    }

    @Override
    public Subtheme add(String title, String description, int id) {
        Subtheme subtheme = new Subtheme();
        Project project = projectService.getProjectById((long) id);
        subtheme.setName(title);
        subtheme.setDescription(description);
        subtheme.setProject(project);
        subthemeRepository.save(subtheme);
        return subtheme;
    }

    @Override
    public Subtheme getByName(String subtheme) {
        return subthemeRepository.getByName(subtheme);
    }

    @Override
    public List<Subtheme> getSubtheme(Long projectId) {
        Project project = projectService.getProjectById(projectId);
        List<Subtheme> subthemeList = project.getSubthemes();
        if (subthemeList == null){
            return null;
        }
        return project.getSubthemes();
    }
}
