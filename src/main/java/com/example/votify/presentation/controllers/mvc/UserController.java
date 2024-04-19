package com.example.votify.presentation.controllers.mvc;

import com.example.votify.exceptions.EntityNotFoundException;
import com.example.votify.presentation.viewModels.SetPasswordViewModel;
import com.example.votify.service.contracts.TokenService;
import com.example.votify.service.contracts.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping
public class UserController {


    private final UserService userService;
    private final TokenService tokenService;

    public UserController(UserService userService, TokenService tokenService) {
        this.userService = userService;
        this.tokenService = tokenService;
    }

    @GetMapping("/set-password")
    public String setPassword(@RequestParam("token") String token,
                              @RequestParam("facilitatorId") long facilitatorId,
                              Model model) {



        if (tokenService.isTokenValid(token, facilitatorId)) {
            model.addAttribute("setPassword", new SetPasswordViewModel());
            return "set-password";
        }
        else {
            return "error";
        }


    }

    @PostMapping("/set-password")
    public String setPassword(@RequestParam("token") String token,
                              @RequestParam("facilitatorId") long facilitatorId,
                              SetPasswordViewModel setPasswordViewModel, Model model) {

        // Check if password and confirm password match
        if (!setPasswordViewModel.getPassword().equals(setPasswordViewModel.getConfirmPassword())) {
            model.addAttribute("passwordMismatchError", "Passwords do not match");
            return "set-password"; // Reload the page with error message
        }

        try {
            userService.setPassword(facilitatorId, setPasswordViewModel.getPassword());
            return "redirect:/login";
        } catch (EntityNotFoundException e) {
            model.addAttribute("error", e.getMessage());
            return "set-password";
        }



    }

}
