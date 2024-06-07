package com.example.votify.presentation.controllers.rest;
import com.example.votify.domain.user.Organization;
import com.example.votify.domain.user.OrganizationType;
import com.example.votify.domain.user.User;
import com.example.votify.exceptions.EntityNotFoundException;
import com.example.votify.exceptions.OrganizationNotFoundException;
import com.example.votify.exceptions.UserNotFoundException;
import com.example.votify.presentation.dtos.FacilitatorDeleteDTO;
import com.example.votify.presentation.dtos.organizationsDTOs.BlockOrganizationRequestDTO;
import com.example.votify.presentation.dtos.organizationsDTOs.ChangeUserPassword;
import com.example.votify.presentation.dtos.organizationsDTOs.UpdateOrganizationDTO;
import com.example.votify.security.CustomUser;
import com.example.votify.service.contracts.OrganizationService;
import com.example.votify.service.contracts.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
    @PatchMapping("/{id}/unblock")
    public ResponseEntity<Void> unblockOrganization(@PathVariable Long id) {

        try{
            organizationService.unblockOrganization(id);
        } catch (EntityNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    @PatchMapping
    public ResponseEntity<Void> updateOrganization(@RequestBody UpdateOrganizationDTO updateOrganizationDTO,
                                                   @AuthenticationPrincipal CustomUser customUser) {

        logger.info("Updating organization {} " , updateOrganizationDTO.toString());
        try{
            Organization organization = organizationService.getOrganizationById(customUser.getOrganizationId());
logger.info("Organization found {}", OrganizationType.valueOf(updateOrganizationDTO.getOrgType()));

            organizationService.updateOrganization(
                    organization,
                    updateOrganizationDTO.getDescription(),
                    OrganizationType.valueOf(updateOrganizationDTO.getOrgType()));
        }catch(OrganizationNotFoundException e){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().build();
    }


    @PatchMapping("/change-password")
    public ResponseEntity<Void> changePassword(@AuthenticationPrincipal CustomUser customUser,
                                               @RequestBody ChangeUserPassword requestDTO) {
        try {
            User user = userService.getUserByID(customUser.getUserId());

            userService.updatePassword(user.getId(), requestDTO.password());
        }catch(UserNotFoundException e){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/facilitator")
    public ResponseEntity<Void> deleteFacilitator(@AuthenticationPrincipal CustomUser customUser, @RequestBody FacilitatorDeleteDTO facilitatorDeleteDTO){
        try{
            userService.deleteFacilitator(customUser.getOrganizationId(), facilitatorDeleteDTO.username());
            return ResponseEntity.noContent().build();
        }catch (UserNotFoundException e){
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrganization(@PathVariable Long id){
        try{
            organizationService.deleteOrganization(id);
            return ResponseEntity.noContent().build();
        }catch(EntityNotFoundException e){
            return ResponseEntity.notFound().build();
        }
    }
}
