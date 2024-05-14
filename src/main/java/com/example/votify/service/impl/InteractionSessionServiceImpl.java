package com.example.votify.service.impl;

import com.example.votify.domain.session.EducationLevel;
import com.example.votify.domain.session.InteractionSession;
import com.example.votify.domain.session.MartialStatus;
import com.example.votify.domain.session.Notes;
import com.example.votify.exceptions.InteractionSessionException;
import com.example.votify.persistance.FlowRepository;
import com.example.votify.persistance.InstallationRepository;
import com.example.votify.persistance.InteractionSessionRepository;
import com.example.votify.persistance.NotesRepository;
import com.example.votify.presentation.dtos.sessionDTOs.AddNotesDTO;
import com.example.votify.service.contracts.InteractionSessionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class InteractionSessionServiceImpl implements InteractionSessionService {

    private final InteractionSessionRepository interactionSessionRepository;
    private final InstallationRepository installationRepository;

    private final FlowRepository flowRepository;
    private final NotesRepository notesRepository;

    public InteractionSessionServiceImpl(InteractionSessionRepository interactionSessionRepository, InstallationRepository installationRepository, FlowRepository flowRepository, NotesRepository notesRepository) {
        this.interactionSessionRepository = interactionSessionRepository;
        this.installationRepository = installationRepository;
        this.flowRepository = flowRepository;
        this.notesRepository = notesRepository;
    }


    public boolean isSessionActiveOnInstallation(Long installationId) {
     if (interactionSessionRepository.findByInstallation_IdAndEndTimeNull(installationId) != null) {
         return true;
     }  else {
         return false;
     }
    }

    @Override
    @Transactional
    public void addFlowToSession(Long installationId, Long flowId) {
        var session = interactionSessionRepository.findByInstallation_IdAndEndTimeNull(installationId);
        var flow = flowRepository.findById(flowId);
        if (flow.isPresent()) {
            session.addFlow(flow.get());
            interactionSessionRepository.save(session);
        } else {
            // Handle the case where either the session or the flow is not found
        }

    }

    @Override
    public List<InteractionSession> getActiveSessionsForOrganization(Long organizationId) {
        return interactionSessionRepository.findByInstallation_Organization_IdAndEndTimeNull(organizationId);
    }

    @Override
    public InteractionSession getInteractionSessionById(long interactionSessionId) {
        return interactionSessionRepository.findById(interactionSessionId).orElseThrow(() -> new InteractionSessionException("Session not found"));
    }

    @Override
    public void addNotesToSession(AddNotesDTO addNotesDTO, long interactionSessionId) {
        final InteractionSession interactionSession = interactionSessionRepository.findById(interactionSessionId).orElseThrow(() -> new InteractionSessionException("Session not found"));
        final Notes note = notesRepository.save(new Notes(
                EducationLevel.valueOf(addNotesDTO.getEducationLevel()),
                MartialStatus.valueOf(addNotesDTO.getMaritalStatus()),
                addNotesDTO.getAge(),
                addNotesDTO.getAdditionalInfo()));
        interactionSession.setNotes(note);
        interactionSessionRepository.save(interactionSession);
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
