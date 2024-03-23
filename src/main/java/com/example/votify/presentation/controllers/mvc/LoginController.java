package com.example.votify.presentation.controllers.mvc;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/login")
public class LoginController {
    @GetMapping
    public String showLogin(HttpSession session, Model model) {
        model.addAttribute("blockedMsg", session.getAttribute("blockedMsg"));
        return "login";
    }


}

