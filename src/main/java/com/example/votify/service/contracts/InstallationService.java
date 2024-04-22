package com.example.votify.service.contracts;

import com.example.votify.domain.project.Flow;
import com.example.votify.domain.session.Installation;

import java.util.List;

public interface InstallationService {

    List<Installation> getAllInstallationsForOrg(Long orgId);

    List<Flow> getFlowsForInstallation(Long installationId);


}
