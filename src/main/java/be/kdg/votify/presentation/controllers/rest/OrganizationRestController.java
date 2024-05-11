package be.kdg.votify.presentation.controllers.rest;
import be.kdg.votify.domain.user.Organization;
import be.kdg.votify.domain.user.User;
import be.kdg.votify.exceptions.OrganizationNotFoundException;
import be.kdg.votify.exceptions.UserNotFoundException;
import be.kdg.votify.presentation.dtos.FacilitatorDeleteDTO;
import be.kdg.votify.presentation.dtos.organizationsDTOs.BlockOrganizationRequestDTO;
import be.kdg.votify.presentation.dtos.organizationsDTOs.ChangeUserPassword;
import be.kdg.votify.presentation.dtos.organizationsDTOs.UpdateOrganizationDTO;
import be.kdg.votify.security.CustomUser;
import be.kdg.votify.service.contracts.OrganizationService;
import be.kdg.votify.service.contracts.UserService;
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

    @PatchMapping
    public ResponseEntity<Void> updateOrganization(@RequestBody UpdateOrganizationDTO updateOrganizationDTO, @AuthenticationPrincipal CustomUser customUser) {
        try{
            Organization organization = organizationService.getOrganizationById(customUser.getOrganizationId());

            organizationService.updateOrganization(
                    organization,
                    updateOrganizationDTO.getDescription(),
                    updateOrganizationDTO.getOrgType());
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
}
