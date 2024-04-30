package com.example.votify.service.impl;

import com.example.votify.domain.project.Flow;
import com.example.votify.domain.session.Installation;
import com.example.votify.persistance.InstallationRepository;
import com.example.votify.service.contracts.InstallationService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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

    @Override
    @Transactional
    public Installation getInstallationWithFlows(Long installationId) {

        return installationRepository.findByIdWithFlows(installationId);
    }
}
