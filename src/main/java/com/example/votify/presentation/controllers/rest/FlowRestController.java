package com.example.votify.presentation.controllers.rest;
import com.example.votify.domain.project.Flow;
import com.example.votify.domain.project.Statement;
import com.example.votify.domain.user.Facilitator;
import com.example.votify.domain.user.OrganisationAdministrator;
import com.example.votify.presentation.dtos.flowDTOs.FlowResponseDTO;
import com.example.votify.presentation.dtos.flowDTOs.NewStatementRequestDTO;
import com.example.votify.presentation.dtos.flowDTOs.StatementResponseDTO;
import com.example.votify.security.CustomUserDetails;
import com.example.votify.service.Impl.FlowServiceImpl;
import com.example.votify.service.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/flows")
public class FlowRestController {

    private final UserService userService;
    private final FlowServiceImpl flowService;

    private final ModelMapper modelMapper;

    public FlowRestController(UserService userService, FlowServiceImpl flowService, ModelMapper modelMapper) {
        this.userService = userService;
        this.flowService = flowService;
        this.modelMapper = modelMapper;
    }

    @GetMapping("/{id}")
    public ResponseEntity<FlowResponseDTO> getAFlow(@AuthenticationPrincipal CustomUserDetails userDetails,
                                                    @PathVariable("id") Long flowId) {

        //Here I check if the facilitator is authorized to get a flow, if not authed i return a response of UNAUTHORIZED
        Facilitator facilitator = userService.getFacilitatorByUserName(userDetails.getUsername());
        if (facilitator == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
        }

        // I return the flow by id
        Flow flow = flowService.getFlowById(flowId);

        // i check if the flow is already exists in the system, if not i return "NOT FOUND" response
        if (flow == null) {
            return ResponseEntity.notFound().build();
        }
        // Here after i check everything, I return the flow to the facilitator with a response OK
        FlowResponseDTO responseDTO = modelMapper.map(flow, FlowResponseDTO.class);
        return ResponseEntity.ok(responseDTO);

    }


    @PatchMapping("/{id}")
    public ResponseEntity<Void> toggleFlowState(@RequestParam(name = "active", defaultValue = "true") boolean active,
                                                @AuthenticationPrincipal CustomUserDetails userDetails, @PathVariable("id") Long flowId) {
        //Here I check if the facilitator is authorized to get a flow, if not authed i return a response of UNAUTHORIZED
        Facilitator facilitator = userService.getFacilitatorByUserName(userDetails.getUsername());
        if (facilitator == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
        }

        // I return the flow by id
        Flow flow = flowService.getFlowById(flowId);


        // I check if the flow is already exists in the system, if not i return "NOT FOUND" response
        if (flow == null) {
            return ResponseEntity.notFound().build();
        }
        // Here I update the flow state either pause or resume the flow base on
        // the param passed "active" and then I return a response NoContent which means success
        boolean updated = flowService.pauseOrResumeFlow(flowId, active);
        if (updated) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.internalServerError().build();
        }
    }

    @PostMapping("/{id}/statement")
    public ResponseEntity<StatementResponseDTO> addFlowStatement(@RequestBody NewStatementRequestDTO requestDTO,
                                                                 @AuthenticationPrincipal CustomUserDetails userDetails, @PathVariable("id") Long flowId) {

        //Here I check if the facilitator is authorized to get a flow, if not authed I return a response of UNAUTHORIZED
        OrganisationAdministrator orgAdmin = userService.getOrganisationAdministratorByUserName(userDetails.getUsername());
        if (orgAdmin == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
        }

        // I check if the flow is already exists in the system, if not I return "NOT FOUND" response
        Flow flow = flowService.getFlowById(flowId);
        if (flow == null) {
            return ResponseEntity.notFound().build();
        }
        // Here I add a new statement and connect it to the Flow
        Statement statement = flowService.addNewStatement(flowId, requestDTO.getStatement(), requestDTO.getStaticVisual(), requestDTO.getDynamicVisual());
        if (statement == null) {
            return ResponseEntity.internalServerError().build();
        }

        StatementResponseDTO responseDTO = modelMapper.map(statement, StatementResponseDTO.class);

        // Here  I return a response ok with a body of new statement data.
        return ResponseEntity.ok(responseDTO);

    }


    @PostMapping("/create")
    public ResponseEntity<FlowResponseDTO> createNewFlow(@RequestBody FlowResponseDTO flowResponseDTO,
                                                         @AuthenticationPrincipal CustomUserDetails userDetails) {
        Facilitator facilitator = userService.getFacilitatorByUserName(userDetails.getUsername());
        if (facilitator == null) {

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
        }
        Flow flow = flowService.createNewFlow(flowResponseDTO);
        FlowResponseDTO responseDTO = modelMapper.map(flow, FlowResponseDTO.class);
        return ResponseEntity.ok(responseDTO);
    }


    // get a list of all flows from the database
    @GetMapping("/all")
    public ResponseEntity<List<FlowResponseDTO>> getAllFlows(@AuthenticationPrincipal CustomUserDetails userDetails) {
        Facilitator facilitator = userService.getFacilitatorByUserName(userDetails.getUsername());
        if (facilitator == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
        } else {
            List<Flow> flows = flowService.getAllFlows();
            List<FlowResponseDTO> responseDTO = flows.stream().map(flow -> modelMapper.map(flow, FlowResponseDTO.class)).toList();
            return ResponseEntity.ok(responseDTO);
        }
    }

    //delete a flow from the database
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteFlowById(@AuthenticationPrincipal CustomUserDetails userDetails, @PathVariable("id") Long flowId) {
        Facilitator facilitator = userService.getFacilitatorByUserName(userDetails.getUsername());
        if (facilitator == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
        }
        Flow flow = flowService.getFlowById(flowId);
        if (flow == null) {
            return ResponseEntity.notFound().build();
        }
        flowService.deleteFlow(flowId);
        return ResponseEntity.noContent().build();
    }


}
