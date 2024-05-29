package com.example.votify.service.impl;

import com.example.votify.persistance.InstallationRepository;
import com.example.votify.persistance.OrganizationRepository;
import com.example.votify.service.contracts.InstallationService;
import com.example.votify.domain.project.Flow;
import com.example.votify.domain.session.Installation;
import com.example.votify.domain.session.InstallationFlow;
import com.example.votify.domain.user.Organization;
import com.example.votify.exceptions.InstallationNotFoundException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class InstallationServiceImp implements InstallationService {

    private final InstallationRepository installationRepository;
    private final OrganizationRepository organizationRepository;

    private Logger logger = LoggerFactory.getLogger(InstallationServiceImp.class);

    public InstallationServiceImp(InstallationRepository installationRepository, OrganizationRepository organizationRepository) {
        this.installationRepository = installationRepository;
        this.organizationRepository = organizationRepository;
    }

    @Override
    @Transactional
    public List<Installation> getAllInstallationsForOrg(Long orgId) {
        return installationRepository.findByOrganization_Id(orgId);
    }

//    @Override
//    @Transactional
//    public Installation getInstallationWithFlows(Long installationId) {
//
//        return installationRepository.findByIdWithFlows(installationId);
//    }

    @Override
    public void deleteInstallationById(Long installationId) {
        installationRepository.deleteById(installationId);
    }

    @Override
    public Installation getInstallationById(Long installationId) {
        return installationRepository.findById(installationId).orElseThrow(() -> new InstallationNotFoundException("Installation was not found"));
    }

    @Override
    @Transactional
    public List<Flow> getFlowsByInstallationId(long installationId) {
        final Installation installation = installationRepository.findById(installationId).orElseThrow(() -> new InstallationNotFoundException("Installation was not found"));
        final List<Flow> flows = new ArrayList<>();
        for (final InstallationFlow installationFlow : installation.getInstallationFlows()) {
            if (installationFlow.getFlow().isActive()) {
                flows.add(installationFlow.getFlow());
            }
        }
        return flows;
    }

    @Override
    public Installation addInstallation(Installation installation, Long organizationId) {
        final Organization organization = organizationRepository.findById(organizationId).orElseThrow(() -> new InstallationNotFoundException("Organization was not found"));
        installation.setOrganization(organization);
        return installationRepository.save(installation);
    }

}
