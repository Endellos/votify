package com.example.votify.presentation.controllers.mvc;
import com.example.votify.presentation.viewModels.FlowViewModel;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class IndexController {

    public String showIndex(){
        return "index";
    }

    @GetMapping("/{id}/add-questions")
    public String addQuestions(@PathVariable int id, Model model){
        FlowViewModel flowViewModel = new FlowViewModel();
        model.addAttribute("id", id);
        model.addAttribute("flow", flowViewModel);
        return "add-questions";
    }

    @GetMapping("/register")
    public String registerOrganization(){
        return "organization-register";
    }

}
