package be.kdg.votify.service.contracts;

import be.kdg.votify.domain.project.Flow;
import be.kdg.votify.domain.session.Installation;

import java.util.List;

public interface InstallationService {

    List<Installation> getAllInstallationsForOrg(Long orgId);

//    Installation getInstallationWithFlows(Long installationId);


    void deleteInstallationById(Long installationId);

    Installation getInstallationById(Long installationId);

    List<Flow> getFlowsByInstallationId(long installationId);

    Installation addInstallation(Installation installation, Long organizationId);
}
