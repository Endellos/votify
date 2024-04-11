package com.example.votify.presentation.controllers.rest;
import com.example.votify.domain.user.Organization;
import com.example.votify.presentation.dtos.organizationsDTOs.BlockOrganizationRequestDTO;
import com.example.votify.presentation.dtos.organizationsDTOs.ChangePasswordRequestDTO;
import com.example.votify.service.contracts.OrganizationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/organizations")
public class OrganizationRestController {


    private final OrganizationService organizationService;
    private final Logger logger;

    public OrganizationRestController(OrganizationService organizationService) {
        this.organizationService = organizationService;
        this.logger = LoggerFactory.getLogger(OrganizationRestController.class);

    }


    @PatchMapping("/{id}/block")
    public ResponseEntity<Void> blockOrganization(@PathVariable Long id, @RequestBody BlockOrganizationRequestDTO requestDTO) {

        Organization organization = organizationService.getOrganizationById(id);
        if (organization == null) {
            return ResponseEntity.notFound().build();
        }


        organizationService.blockOrganization(id, requestDTO.getBlocked(), requestDTO.getDaysBlocked());
        return ResponseEntity.noContent().build();
    }


//    @PatchMapping("/{id}/change-password")
//    public ResponseEntity<Void> changePassword(@PathVariable Long id,
//                                               @RequestBody ChangePasswordRequestDTO requestDTO) {
//
//        Organization organization = organizationService.getOrganizationById(id);
//        if (organization == null) {
//            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//        }
//
//        if (!requestDTO.getNewPassword().equals(requestDTO.getConfirmNewPassword())) {
//            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
//        }
//        organizationService.changePassword(id, requestDTO.getNewPassword());
//        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
//    }
}
