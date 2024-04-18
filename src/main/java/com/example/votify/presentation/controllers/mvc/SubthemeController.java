package com.example.votify.presentation.controllers.mvc;

import com.example.votify.domain.project.Project;
import com.example.votify.domain.project.Subtheme;
import com.example.votify.presentation.viewModels.FlowViewModel;
import com.example.votify.presentation.viewModels.SubthemeViewModel;
import com.example.votify.service.contracts.ProjectService;
import com.example.votify.service.contracts.SubthemeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/{projectId}")
public class SubthemeController {
    private final SubthemeService subthemeService;
    private final ProjectService projectService;

    public SubthemeController(SubthemeService subthemeService, ProjectService projectService) {
        this.subthemeService = subthemeService;
        this.projectService = projectService;
    }

    @GetMapping("/create-subtheme")
    public String createSubtheme(@PathVariable("projectId") int projectId){
        return "create-subtheme";
    }

    @GetMapping("/subthemes")
    public String getSubthemes(@PathVariable("projectId") Long projectId, Model model){
        Project project = projectService.findById(projectId);
        List<Subtheme> subthemes = subthemeService.getSubthemeAndFlows(project.getId());
        System.out.println(subthemes);
        List<SubthemeViewModel> subthemeViewModels = subthemes
                            .stream()
                            .map(subtheme -> {
                                SubthemeViewModel subthemeViewModel = subtheme.fromDomain(subtheme);

                                List<FlowViewModel> flowViewModels = subtheme.getFlows()
                                        .stream()
                                        .map(flow -> flow.fromDomain(flow))
                                        .toList();

                                subthemeViewModel.setFlows(flowViewModels);
                                return subthemeViewModel;
                            })
                            .toList();
        System.out.println(subthemeViewModels);
        model.addAttribute("subthemes", subthemeViewModels);
        model.addAttribute("projectName", project.getName());
        return "subthemesForProject";
    }

}
