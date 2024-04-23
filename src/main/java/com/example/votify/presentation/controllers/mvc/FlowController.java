package com.example.votify.presentation.controllers.mvc;

import com.example.votify.presentation.viewModels.FlowViewModel;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("{id}")
public class FlowController {

    @GetMapping("/create-flows")
    public String createFlows(@PathVariable("id") int projectId, Model model){
        FlowViewModel flowViewModel = new FlowViewModel();
        model.addAttribute("flow", flowViewModel);
        model.addAttribute("projectId", projectId);
        return "create-flows";
    }
}
