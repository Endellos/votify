package com.example.votify.presentation.controllers.mvc;

import com.example.votify.exceptions.EntityNotFoundException;
import com.example.votify.presentation.viewModels.SetPasswordViewModel;
import com.example.votify.service.contracts.TokenService;
import com.example.votify.service.contracts.UserService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.*;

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
        } else {
            model.addAttribute("error", "Invalid token");
            return "error";
        }
    }

    @PostMapping("/set-password")
    public String setPassword(@RequestParam("token") String token,
                              @RequestParam("facilitatorId") long facilitatorId,
                              @ModelAttribute("setPassword") @Valid SetPasswordViewModel setPasswordViewModel, BindingResult bindingResult, Model model) {

        if (!setPasswordViewModel.getPassword().equals(setPasswordViewModel.getConfirmPassword())) {
            bindingResult.rejectValue("confirmPassword", "passwordMismatch", "Passwords do not match");
            model.addAttribute("error", "Passwords do not match");
            // Return the same view without redirection
            return "set-password";
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("error",  bindingResult.getFieldError().getDefaultMessage());
            return "set-password";
        }

        try {
            userService.updatePassword(facilitatorId, setPasswordViewModel.getPassword());
            return "redirect:/login";
        } catch (EntityNotFoundException e) {
            model.addAttribute("error", e.getMessage());
            // Return the same view without redirection
            return "set-password";
        }



    }

}
