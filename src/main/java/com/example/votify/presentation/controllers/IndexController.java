package com.example.votify.presentation.controllers;
import com.example.votify.viewmodel.FlowViewModel;
import com.example.votify.viewmodel.ProjectViewModel;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/")
public class IndexController {

    public String showIndex(){
        return "index";
    }

    @GetMapping("/new-project")
    public String newProject(Model model){
        ProjectViewModel projectViewModel = new ProjectViewModel();
        model.addAttribute("project", projectViewModel);
        return "create-project";
    }
    @GetMapping("/new-subtheme")
    public String createSubtheme(Model model){
        ProjectViewModel projectViewModel = new ProjectViewModel();
        model.addAttribute("subtheme", projectViewModel);
        return "create-subtheme";
    }

    @GetMapping("/create-flows")
    public String createFlows(Model model){
        return "create-flows";
    }

    @GetMapping("/{id}/add-questions")
    public String addQuestions(@PathVariable int id, Model model){
        FlowViewModel flowViewModel = new FlowViewModel();
        model.addAttribute("id", id);
        model.addAttribute("flow", flowViewModel);
        return "add-questions";
    }
}
