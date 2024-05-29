package com.example.votify.service.contracts;

public interface InteractionSessionService {

    void startSession(Long installationId);

    void endSession(Long installationId);
    boolean isSessionActiveOnInstallation(Long installationId);

    void addFlowToSession(Long installationId, Long flowId);
}
