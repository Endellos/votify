package com.example.votify.presentation.controllers.rest;

import com.example.votify.domain.project.Flow;
import com.example.votify.domain.session.*;
import com.example.votify.exceptions.InstallationNotFoundException;
import com.example.votify.presentation.dtos.sessionDTOs.AddNotesDTO;
import com.example.votify.presentation.dtos.sessionDTOs.StartInteractionSessionDTO;
import com.example.votify.service.contracts.InstallationService;
import com.example.votify.service.contracts.InteractionSessionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/interaction-session")
public class InteractionSessionRestController {
    private final InteractionSessionService interactionSessionService;
    private final InstallationService installationService;

    public InteractionSessionRestController(InteractionSessionService interactionSessionService, InstallationService installationService) {
        this.interactionSessionService = interactionSessionService;
        this.installationService = installationService;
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

    @PostMapping("/{interactionSessionId}/notes")
    public ResponseEntity<Void> addNotes(@RequestBody AddNotesDTO addNotesDTO, @PathVariable long interactionSessionId) {
        try {
//            final Notes notes = new Notes(EducationLevel.valueOf(addNotesDTO.getEducationLevel()), MartialStatus.valueOf(addNotesDTO.getMaritalStatus()), addNotesDTO.getAge(), addNotesDTO.getAdditionalInfo());
            interactionSessionService.addNotesToSession(addNotesDTO, interactionSessionId);
            return ResponseEntity.status(HttpStatus.CREATED).build();
        } catch (InstallationNotFoundException e) {
            return ResponseEntity.notFound().build();
        }


    }
}
