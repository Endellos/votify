package be.kdg.votify.service.impl;

import be.kdg.votify.exceptions.FlowIsInInstallationException;
import be.kdg.votify.exceptions.FlowNotFoundException;
import be.kdg.votify.exceptions.InstallationNotFoundException;
import be.kdg.votify.persistance.FlowRepository;
import be.kdg.votify.persistance.InstallationFlowRepository;
import be.kdg.votify.persistance.InstallationRepository;
import be.kdg.votify.service.contracts.InstallationFlowService;
import be.kdg.votify.domain.session.InstallationFlow;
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
