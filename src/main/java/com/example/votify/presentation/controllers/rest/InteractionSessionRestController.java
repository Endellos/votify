package com.example.votify.presentation.controllers.rest;

import com.example.votify.presentation.dtos.sessionDTOs.StartInteractionSessionDTO;
import com.example.votify.service.contracts.InteractionSessionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/interaction-session")
public class InteractionSessionRestController {
    private final InteractionSessionService interactionSessionService;

    public InteractionSessionRestController(InteractionSessionService interactionSessionService) {
        this.interactionSessionService = interactionSessionService;
    }

    @PostMapping("/start")
    public ResponseEntity<Void> startSession(@RequestBody StartInteractionSessionDTO startInteractionSessionDTO) {

        var installationId = startInteractionSessionDTO.getInstallationId();
        var flowId = startInteractionSessionDTO.getFlowId();
//        check if there is an active session on the installation
        if (!interactionSessionService.isSessionActiveOnInstallation(installationId)) {
            interactionSessionService.startSession(installationId);
        }
        interactionSessionService.addFlowToSession(installationId, flowId);
        return ResponseEntity.ok().build();

    }

    @PostMapping("/end")
    public ResponseEntity<Void> endSession(@RequestBody Long installationId) {

        interactionSessionService.endSession(installationId);
        return ResponseEntity.ok().build();
    }
}
