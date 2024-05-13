package com.example.votify.service.contracts;
import com.example.votify.domain.project.Project;
import com.example.votify.domain.project.Subtheme;
import com.example.votify.domain.user.Organization;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProjectService {
    Project createNewProject(Project project);
    void deleteProjectById(Long id);
    Project updateProject(Project project);
    Project getProjectById(Long id);
    List<Project> getAllProjects(Organization organizationById);

    Project getProjectByName(String title);

    List<Subtheme> getSubthemesById(Long projectId);
}
