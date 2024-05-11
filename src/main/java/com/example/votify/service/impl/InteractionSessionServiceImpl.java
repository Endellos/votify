package com.example.votify.service.impl;

import com.example.votify.domain.session.InteractionSession;
import com.example.votify.persistance.FlowRepository;
import com.example.votify.persistance.InstallationRepository;
import com.example.votify.persistance.InteractionSessionRepository;
import com.example.votify.service.contracts.InteractionSessionService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class InteractionSessionServiceImpl implements InteractionSessionService {

    private final InteractionSessionRepository interactionSessionRepository;
    private final InstallationRepository installationRepository;

    private final FlowRepository flowRepository;

    public InteractionSessionServiceImpl(InteractionSessionRepository interactionSessionRepository, InstallationRepository installationRepository, FlowRepository flowRepository) {
        this.interactionSessionRepository = interactionSessionRepository;
        this.installationRepository = installationRepository;
        this.flowRepository = flowRepository;
    }


    public boolean isSessionActiveOnInstallation(Long installationId) {
     if (interactionSessionRepository.findByInstallation_IdAndEndTimeNull(installationId) != null) {
         return true;
     }  else {
         return false;
     }
    }

    @Override
    public void addFlowToSession(Long installationId, Long flowId) {
        var session = interactionSessionRepository.findByInstallation_IdAndEndTimeNull(installationId);
        var flow = flowRepository.findById(flowId);
        session.addFlow(flow.get());
        interactionSessionRepository.save(session);
    }

    @Override
    public List<InteractionSession> getActiveSessionsForOrganization(Long organizationId) {
        return interactionSessionRepository.findByInstallation_Organization_IdAndEndTimeNull(organizationId);
    }

    @Override
    public void startSession(Long installationId) {
       var session =  new InteractionSession();
       session.setStartTime(LocalDateTime.now());
       session.setInstallation(installationRepository.findById(installationId).get());

        interactionSessionRepository.save(session);
    }

    @Override

    public void endSession(Long installationId) {
        var session = interactionSessionRepository.findByInstallation_IdAndEndTimeNull(installationId);
        //    TODO: localdatetime.now - timeout time
        session.setEndTime(LocalDateTime.now());
        interactionSessionRepository.save(session);
    }
}
