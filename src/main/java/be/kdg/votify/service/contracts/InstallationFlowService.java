package com.example.votify.service.contracts;

import com.example.votify.domain.session.InstallationFlow;

public interface InstallationFlowService {

    void removeFlow(Long installationId, Long flowId);

    InstallationFlow addFlow(Long installationId, Long flowId);
}
