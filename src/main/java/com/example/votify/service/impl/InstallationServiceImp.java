package com.example.votify.service.impl;

import com.example.votify.domain.project.Flow;
import com.example.votify.domain.session.Installation;
import com.example.votify.persistance.InstallationRepository;
import com.example.votify.service.contracts.InstallationService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstallationServiceImp implements InstallationService {

    private InstallationRepository installationRepository;

    public InstallationServiceImp(InstallationRepository installationRepository) {
        this.installationRepository = installationRepository;
    }
    @Override
    public List<Installation> getAllInstallationsForOrg(Long orgId) {
        return installationRepository.findByOrganization_Id(orgId);
    }

    @Override
    @Transactional
    public List<Flow> getFlowsForInstallation(Long installationId) {
        return installationRepository.findById(installationId).get().getFlows();
    }
}
