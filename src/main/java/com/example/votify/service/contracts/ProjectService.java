package com.example.votify.service.contracts;
import com.example.votify.domain.project.Project;
import com.example.votify.domain.project.Subtheme;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface ProjectService {
    Project createNewProject(Project project);
    void deleteProjectById(Long id);
    Project updateProject(Project project);
    Optional<Project> getProjectById(Long id);
    List<Project> getAllProjects();

    Project getProjectByName(String title);

    List<Subtheme> getSubthemesById(Long projectId);
}
