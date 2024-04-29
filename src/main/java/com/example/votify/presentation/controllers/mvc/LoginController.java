package com.example.votify.presentation.controllers.mvc;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class LoginController {
    @GetMapping("/login")
    public String showLogin(HttpSession session, Model model) {

        // passing the blocking message to the template.
        String blockedMsg = ((String) session.getAttribute("blockedMsg"));
        session.removeAttribute("blockedMsg");
        model.addAttribute("blockedMsg", blockedMsg);

        return "organisation-login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}

