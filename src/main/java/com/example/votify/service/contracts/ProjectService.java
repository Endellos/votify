package com.example.votify.service.contracts;
import com.example.votify.domain.project.Project;
import com.example.votify.domain.project.Subtheme;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface ProjectService {
    Project createNewProject(Project project);
    Project getProjectByName(String title);
    Project findById(Long id);
}
