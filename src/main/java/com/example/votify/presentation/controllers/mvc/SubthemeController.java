package com.example.votify.presentation.controllers.mvc;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/{id}")
public class SubthemeController {

    @GetMapping("/create-subtheme")
    public String createSubtheme(@PathVariable("id") int projectId){
        return "create-subtheme";
    }

}
