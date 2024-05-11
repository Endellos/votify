package be.kdg.votify.service.contracts;
import be.kdg.votify.domain.project.Project;
import be.kdg.votify.domain.project.Subtheme;
import be.kdg.votify.domain.user.Organization;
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
