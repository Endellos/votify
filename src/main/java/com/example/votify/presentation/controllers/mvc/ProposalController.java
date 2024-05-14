package com.example.votify.presentation.controllers.mvc;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/proposal")
public class ProposalController {


    private final Logger logger;

    public ProposalController() {
        this.logger = LoggerFactory.getLogger(ProposalController.class);
    }


    @GetMapping
    public String loadAddProposalPage(Model model, @RequestParam(value = "email") String email,
                                      @RequestParam("subthemeId") Long subthemeId) {
        logger.info("Loading add proposal page...");

        model.addAttribute("email", email);
        model.addAttribute("subthemeId", subthemeId);

        return "proposals/create-proposal";
    }


}
