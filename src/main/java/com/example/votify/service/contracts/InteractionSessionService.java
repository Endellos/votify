package com.example.votify.service.contracts;

import com.example.votify.domain.session.InteractionSession;

import java.util.List;

public interface InteractionSessionService {

    void startSession(Long installationId);

    void endSession(Long installationId);
    boolean isSessionActiveOnInstallation(Long installationId);

    void addFlowToSession(Long installationId, Long flowId);

    List<InteractionSession> getActiveSessionsForOrganization(Long organizationId);
}
