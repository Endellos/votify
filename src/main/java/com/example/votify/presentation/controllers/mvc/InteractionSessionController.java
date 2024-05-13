package com.example.votify.presentation.controllers.mvc;


import com.example.votify.domain.session.Installation;
import com.example.votify.presentation.viewModels.NotesViewModel;
import com.example.votify.security.CustomUser;
import com.example.votify.service.contracts.InteractionSessionService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/interaction-session")
public class InteractionSessionController {

    private final InteractionSessionService interactionSessionService;



    public InteractionSessionController(InteractionSessionService interactionSessionService) {
        this.interactionSessionService = interactionSessionService;
    }


    @GetMapping
    public String getActiveSessions(@AuthenticationPrincipal CustomUser customUser, Model model) {
        var sessions = interactionSessionService.getActiveSessionsForOrganization(customUser.getOrganizationId());
        model.addAttribute("interactionSessions", sessions);
        return "active-interaction-session";
    }

    @GetMapping("/{interactionSessionId}/notes")
    public String interactionSessionNotes(@PathVariable("interactionSessionId") long interactionSessionId, Model model) {
        model.addAttribute("interactionSessionId", interactionSessionId);
        model.addAttribute("installationNotes", new NotesViewModel());
        return "/organization/session-notes";
    }
}
