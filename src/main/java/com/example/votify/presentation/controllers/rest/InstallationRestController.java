package com.example.votify.presentation.controllers.rest;

import com.example.votify.domain.session.Installation;
import com.example.votify.domain.session.InstallationFlow;
import com.example.votify.exceptions.FlowIsInInstallationException;
import com.example.votify.exceptions.FlowNotFoundException;
import com.example.votify.exceptions.InstallationNotFoundException;
import com.example.votify.presentation.dtos.flowDTOs.FlowResponseDTO;
import com.example.votify.service.contracts.InstallationFlowService;
import com.example.votify.service.contracts.InstallationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/installation")
public class InstallationRestController {
    private final InstallationService installationService;
    private final InstallationFlowService installationFlowService;

    public InstallationRestController(InstallationService installationService, InstallationFlowService installationFlowService) {
        this.installationService = installationService;
        this.installationFlowService = installationFlowService;
    }

    @DeleteMapping("/{installationId}")
    public ResponseEntity<Void> deleteInstallationById(@PathVariable Long installationId) {
        try{
            Installation installation = installationService.getInstallationById(installationId);
            System.out.println("HERE" + installation.getLocation().name());
            installationService.deleteInstallationById(installationId);
        }catch (Exception e){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{installationId}/flows/{flowId}")
    public ResponseEntity<Void> removeFlowFromInstallation(@PathVariable Long installationId, @PathVariable Long flowId){
        try{
            installationFlowService.removeFlow(installationId, flowId);
            return ResponseEntity.noContent().build();
        }catch (Exception e){
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/{installationId}/flows/{flowId}")
    public ResponseEntity<FlowResponseDTO> addFlowToInstallation(@PathVariable Long installationId, @PathVariable Long flowId){
        try{
            final InstallationFlow installationFlow = installationFlowService.addFlow(installationId, flowId);
            return ResponseEntity.ok(new FlowResponseDTO(installationFlow.getFlow()));
        }catch (FlowIsInInstallationException e){
            return ResponseEntity.status(409).build();
        }catch (InstallationNotFoundException e){
            return ResponseEntity.notFound().build();
        }catch (FlowNotFoundException e){
            return ResponseEntity.badRequest().build();
        }
    }
}
