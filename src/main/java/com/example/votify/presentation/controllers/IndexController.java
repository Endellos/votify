package com.example.votify.presentation.controllers;
import com.example.votify.viewmodel.ProjectViewModel;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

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
}
