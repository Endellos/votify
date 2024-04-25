package com.example.votify.presentation.controllers.rest;
import com.example.votify.domain.user.Organization;
import com.example.votify.domain.user.User;
import com.example.votify.exceptions.OrganizationNotFoundException;
import com.example.votify.exceptions.UserNotFoundException;
import com.example.votify.presentation.dtos.organizationsDTOs.BlockOrganizationRequestDTO;
import com.example.votify.presentation.dtos.organizationsDTOs.ChangePasswordRequestDTO;
import com.example.votify.presentation.dtos.organizationsDTOs.UpdateOrganizationDTO;
import com.example.votify.security.CustomUser;
import com.example.votify.service.contracts.OrganizationService;
import com.example.votify.service.contracts.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/organizations")
public class OrganizationRestController {


    private final OrganizationService organizationService;
    private final UserService userService;
    private final Logger logger;

    public OrganizationRestController(OrganizationService organizationService, UserService userService) {
        this.organizationService = organizationService;
        this.userService = userService;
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

    @PatchMapping
    public ResponseEntity<Void> updateOrganization(@RequestBody UpdateOrganizationDTO updateOrganizationDTO, @AuthenticationPrincipal CustomUser customUser) {
        try{
            Organization organization = organizationService.getOrganizationById(customUser.getOrganizationId());
            User user = userService.getUserByID(customUser.getUserId());

            organizationService.updateOrganization(
                    organization,
                    updateOrganizationDTO.getDescription(),
                    updateOrganizationDTO.getOrgType());
            userService.updatePassword(
                    user.getId(),
                    updateOrganizationDTO.getPassword());
        }catch(OrganizationNotFoundException | UserNotFoundException e){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().build();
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
