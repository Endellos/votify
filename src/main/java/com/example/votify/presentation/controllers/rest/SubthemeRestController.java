package com.example.votify.presentation.controllers.rest;

import com.example.votify.domain.project.Subtheme;
import com.example.votify.presentation.dtos.subthemeDTOs.AddSubthemeDTO;
import com.example.votify.presentation.dtos.subthemeDTOs.SubthemeDTO;
import com.example.votify.service.contracts.SubthemeService;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/{id}/subtheme")
public class SubthemeRestController {
    private final SubthemeService subthemeService;
    private final ModelMapper modelMapper;

    public SubthemeRestController(SubthemeService subthemeService, ModelMapper modelMapper) {
        this.subthemeService = subthemeService;
        this.modelMapper = modelMapper;
    }

    @PostMapping
    public ResponseEntity<SubthemeDTO> createSubtheme(@PathVariable("id") int projectId,
                                                      @RequestBody @Valid AddSubthemeDTO addSubthemeDTO) {
        final Subtheme subtheme = subthemeService.add(
                addSubthemeDTO.title(),
                addSubthemeDTO.description(),
                projectId
        );

        final SubthemeDTO subthemeDTO = modelMapper.map(
                subtheme,
                SubthemeDTO.class
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(subthemeDTO);
    }

    @GetMapping
    public ResponseEntity<List<SubthemeDTO>> getSubthemes(@PathVariable("id") Long projectId){
        System.out.println("HERE");
        final List<Subtheme> subthemes = subthemeService.getSubtheme(projectId);

        final List<SubthemeDTO> subthemesDTOs = Collections.singletonList(modelMapper.map(
                subthemes,
                SubthemeDTO.class
        ));
        return ResponseEntity.status(HttpStatus.OK).body(subthemesDTOs);
    }
}
