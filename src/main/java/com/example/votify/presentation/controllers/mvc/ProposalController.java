package com.example.votify.presentation.controllers.mvc;

import com.example.votify.security.CustomUser;
import com.example.votify.service.contracts.ProposalService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/proposal")
public class ProposalController {


    private final Logger logger;
    private final ProposalService proposalService;

    public ProposalController(ProposalService proposalService) {
        this.proposalService = proposalService;
        this.logger = LoggerFactory.getLogger(ProposalController.class);
    }


    @GetMapping("/add")
    public String loadAddProposalPage(Model model, @RequestParam(value = "email") String email,
                                      @RequestParam("subthemeId") Long subthemeId) {
        logger.info("Loading add proposal page...");

        model.addAttribute("email", email);
        model.addAttribute("subthemeId", subthemeId);

        return "proposals/create-proposal";
    }

    @GetMapping("/subtheme/{subthemeId}")
    public String proposalsOfSubthemePage(Model model, @PathVariable Long subthemeId) {
        logger.info("Loading proposals of subtheme page...");
        model.addAttribute("proposals", proposalService.getAllProposalsOfSubtheme(subthemeId));


        return "proposals/proposals";
    }

    @GetMapping
    public String singleProposal(Model model, @RequestParam("proposalId") Long proposalId) {
        logger.info("Loading single proposal page...");


        model.addAttribute("proposal", proposalService.getProposalById(proposalId));
        return "proposals/one-proposal";
    }


}
