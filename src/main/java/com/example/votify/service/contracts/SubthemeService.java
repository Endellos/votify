package com.example.votify.service.contracts;

import com.example.votify.domain.project.Subtheme;

import java.util.List;

public interface SubthemeService {

    Subtheme add(String title, String description, int id);

    Subtheme getByName(String subtheme);

    List<Subtheme> getSubtheme(Long projectId);
}
