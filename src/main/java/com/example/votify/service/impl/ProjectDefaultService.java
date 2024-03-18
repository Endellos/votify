<<<<<<< HEAD:src/main/java/com/example/votify/service/ProjectDefaultService.java
package com.example.votify.service;
=======
package com.example.votify.service.impl;

>>>>>>> origin/createProject:src/main/java/com/example/votify/service/impl/ProjectDefaultService.java
import com.example.votify.domain.project.Project;
import com.example.votify.persistance.ProjectRepository;
import com.example.votify.service.contracts.ProjectService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProjectDefaultService implements ProjectService {

    private final ProjectRepository projectRepository;


    public ProjectDefaultService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public Project createNewProject(Project project) {
       return projectRepository.save(project);
    }


    @Override
    public void deleteProjectById(Long id) {

    }

    @Override
    public Project updateProject(Project project) {
        return null;
    }

    @Override
    public Project getProjectById(Long id) {
        return null;
    }

    @Override
    public List<Project> getAllProjects() {
        return null;
    }

    @Override
    public Project getProjectByName(String title) {
        return projectRepository.findByName(title).orElse(null);
    }
}
