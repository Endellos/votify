package be.kdg.votify.service.contracts;

import be.kdg.votify.domain.session.InstallationFlow;

public interface InstallationFlowService {

    void removeFlow(Long installationId, Long flowId);

    InstallationFlow addFlow(Long installationId, Long flowId);
}
