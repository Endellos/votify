package com.example.votify.service.impl;

import com.example.votify.domain.project.Flow;
import com.example.votify.domain.session.Installation;
import com.example.votify.domain.session.InstallationFlow;
import com.example.votify.exceptions.InstallationNotFoundException;
import com.example.votify.persistance.InstallationRepository;
import com.example.votify.service.contracts.InstallationService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class InstallationServiceImp implements InstallationService {

    private final InstallationRepository installationRepository;

    private Logger logger= LoggerFactory.getLogger(InstallationServiceImp.class);

    public InstallationServiceImp(InstallationRepository installationRepository) {
        this.installationRepository = installationRepository;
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
        for(final InstallationFlow installationFlow : installation.getInstallationFlows()){
            flows.add(installationFlow.getFlow());
        }
        return flows;
    }

}
