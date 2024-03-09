package com.example.votify.service.contracts;
import com.example.votify.domain.project.Project;
import org.springframework.stereotype.Service;

@Service
public interface ProjectService {
    Project addNewProject();
    Void deleteProjectById(Long id);
    Project updateProject(Project project);
}
