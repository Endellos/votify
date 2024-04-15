package com.example.votify.presentation.controllers.mvc;

import com.example.votify.domain.project.Subtheme;
import com.example.votify.service.contracts.SubthemeService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/{projectId}")
public class SubthemeController {
    private final SubthemeService subthemeService;

    public SubthemeController(SubthemeService subthemeService) {
        this.subthemeService = subthemeService;
    }

    @GetMapping("/create-subtheme")
    public String createSubtheme(@PathVariable("projectId") int projectId){
        return "create-subtheme";
    }

    @GetMapping("/subthemes")
    public String getSubthemes(@PathVariable("projectId") Long projectId){
        List<Subtheme> subthemes = subthemeService.getSubthemeAndFlows(projectId);
        return "subthemesForProject";
    }

}
