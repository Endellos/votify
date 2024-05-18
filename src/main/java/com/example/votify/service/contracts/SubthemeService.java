package com.example.votify.service.contracts;

import com.example.votify.domain.project.Subtheme;

import java.util.List;
import java.util.Optional;

public interface SubthemeService {

    Subtheme add(String title, String description, Long id);

    Subtheme getByNameAndProjectId(String subtheme, Long projectId);

    List<Subtheme> getSubtheme(Long projectId);
    Subtheme getSubthemeById(Long subthemeId);

    Subtheme updateSubtheme(Subtheme subtheme);

    List<Subtheme> getSubthemeAndFlows(Long projectId);
}
