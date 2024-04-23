package com.example.votify.presentation.controllers.rest;
import com.example.votify.domain.user.Organization;
import com.example.votify.domain.user.OrganizationAdministrator;
import com.example.votify.domain.user.User;
import com.example.votify.presentation.dtos.organizationsDTOs.BlockOrganizationRequestDTO;
import com.example.votify.presentation.dtos.organizationsDTOs.ChangePasswordRequestDTO;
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




    @PatchMapping("/change-password")  // Define a specific path since we have many patch mappings
    public ResponseEntity<Void> changePassword(@AuthenticationPrincipal CustomUser userDetails,
                                               @RequestBody ChangePasswordRequestDTO requestDTO) {

        if (!requestDTO.getNewPassword().equals(requestDTO.getConfirmNewPassword())) {
            return ResponseEntity.badRequest().build();
        }

        Long orgAdminId = userDetails.getUserId();
        User user = userService.findById(orgAdminId);

        if (user == null) {
            return ResponseEntity.notFound().build();
        }

        userService.changePassword(orgAdminId, requestDTO.getNewPassword());
        return ResponseEntity.noContent().build();
    }

}