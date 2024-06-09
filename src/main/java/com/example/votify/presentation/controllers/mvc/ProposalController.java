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

    @GetMapping("/")
    public String proposalsOfSubthemePage(Model model, @AuthenticationPrincipal CustomUser customUser) {
        logger.info("Loading proposals of subtheme page...");
        model.addAttribute("proposals", proposalService.getProposalsByOrganizationId(customUser.getOrganizationId()));


        return "proposals/proposals";
    }

    @GetMapping("{proposalId}")
    public String singleProposal(Model model, @PathVariable("proposalId") Long proposalId, @AuthenticationPrincipal CustomUser customUser) {
        logger.info("Loading single proposal page...");
      if(proposalService.isUsersOrganizationOwnerOfProposal(customUser.getOrganizationId(), proposalId)){
          var proposal =  proposalService.getProposalById(proposalId);
          var formatedDate = proposal.getCreationTime().format(java.time.format.DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm"));
          model.addAttribute("proposal", proposal);
            model.addAttribute("formatedDate", formatedDate);
          return "proposals/one-proposal";
        }
       else {
          model.addAttribute("errorCode", 403);
          model.addAttribute("errorMessage", "You do not have permission to view this proposal.");
           return "error";
       }
    }


}
