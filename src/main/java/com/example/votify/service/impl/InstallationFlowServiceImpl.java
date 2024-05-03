package com.example.votify.service.impl;

import com.example.votify.domain.session.InstallationFlow;
import com.example.votify.exceptions.FlowIsInInstallationException;
import com.example.votify.exceptions.FlowNotFoundException;
import com.example.votify.exceptions.InstallationNotFoundException;
import com.example.votify.persistance.FlowRepository;
import com.example.votify.persistance.InstallationFlowRepository;
import com.example.votify.persistance.InstallationRepository;
import com.example.votify.service.contracts.InstallationFlowService;
import com.example.votify.service.contracts.InstallationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class InstallationFlowServiceImpl implements InstallationFlowService {
    private final InstallationFlowRepository installationFlowRepository;
    private final FlowRepository flowRepository;
    private final InstallationRepository installationRepository;

    public InstallationFlowServiceImpl(InstallationFlowRepository installationFlowRepository, FlowRepository flowRepository, InstallationRepository installationRepository) {
        this.installationFlowRepository = installationFlowRepository;
        this.flowRepository = flowRepository;
        this.installationRepository = installationRepository;
    }


    @Override
    @Transactional
    public void removeFlow(Long installationId, Long flowId) {
        installationFlowRepository.deleteByInstallationIdAndFlowId(installationId, flowId);
    }

    @Override
    public InstallationFlow addFlow(Long installationId, Long flowId) {
        final InstallationFlow installationFlow = installationFlowRepository.findByInstallationIdAndFlowId(installationId, flowId).orElse(null);
        if (installationFlow != null) {
            throw new FlowIsInInstallationException("This flow is already in installation");
        }
        return installationFlowRepository
                .save(
                        new InstallationFlow(
                                installationRepository.findById(installationId)
                                        .orElseThrow(() -> new InstallationNotFoundException("Installation was not found")),
                                flowRepository.findById(flowId)
                                        .orElseThrow(() -> new FlowNotFoundException("Flow was not found"))));
    }
}
