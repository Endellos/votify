package com.example.votify.presentation.controllers.mvc;

import com.example.votify.domain.project.Flow;
import com.example.votify.domain.project.Subtheme;
import com.example.votify.presentation.viewModels.FlowViewModel;
import com.example.votify.presentation.viewModels.SubthemeViewModel;
import com.example.votify.service.contracts.SubthemeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.swing.text.FlowView;
import java.util.ArrayList;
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
    public String getSubthemes(@PathVariable("projectId") Long projectId, Model model){
        List<Subtheme> subthemes = subthemeService.getSubthemeAndFlows(projectId);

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


        model.addAttribute("subthemes", subthemeViewModels);
        return "subthemesForProject";
    }

}
