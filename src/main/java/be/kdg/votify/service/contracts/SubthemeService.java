package be.kdg.votify.service.contracts;

import be.kdg.votify.domain.project.Subtheme;

import java.util.List;

public interface SubthemeService {

    Subtheme add(String title, String description, Long id);

    Subtheme getByNameAndProjectId(String subtheme, int projectId);

    List<Subtheme> getSubtheme(Long projectId);

    Subtheme updateSubtheme(Subtheme subtheme);

    List<Subtheme> getSubthemeAndFlows(Long projectId);
}
