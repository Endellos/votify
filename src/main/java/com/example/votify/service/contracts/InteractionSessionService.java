package com.example.votify.service.contracts;

import com.example.votify.domain.session.InteractionSession;
import com.example.votify.domain.session.Notes;
import com.example.votify.presentation.dtos.sessionDTOs.AddNotesDTO;

import java.util.List;

public interface InteractionSessionService {

    void startSession(Long installationId);

    void endSession(Long installationId);
    boolean isSessionActiveOnInstallation(Long installationId);

    void addFlowToSession(Long installationId, Long flowId);

    List<InteractionSession> getActiveSessionsForOrganization(Long organizationId);

    InteractionSession getInteractionSessionById(long interactionSessionId);

    void addNotesToSession(AddNotesDTO addNotesDTO, long interactionSessionId);
}
