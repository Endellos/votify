package com.example.votify.presentation.controllers.rest;


import com.example.votify.domain.project.Subtheme;


import com.example.votify.exceptions.ProjectNotFoundException;
import com.example.votify.presentation.dtos.subthemeDTOs.AddSubthemeDTO;
import com.example.votify.presentation.dtos.subthemeDTOs.SubthemeDTO;
import com.example.votify.service.contracts.SubthemeService;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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

    Logger logger = LoggerFactory.getLogger(this.getClass());

    public SubthemeRestController(SubthemeService subthemeService, ModelMapper modelMapper) {
        this.subthemeService = subthemeService;
        this.modelMapper = modelMapper;
    }

    @PostMapping
    public ResponseEntity<SubthemeDTO> createSubtheme(@PathVariable("id") Long projectId,
                                                      @RequestBody @Valid AddSubthemeDTO addSubthemeDTO) {


        try {
            final Subtheme subtheme = subthemeService.add(
                    addSubthemeDTO.title(),
                    addSubthemeDTO.description(),
                    projectId
            );
            final SubthemeDTO subthemeDTO = new SubthemeDTO();
            subthemeDTO.setName(subtheme.getName());
            return ResponseEntity.status(HttpStatus.CREATED).body(subthemeDTO);

        } catch (ProjectNotFoundException e) {
            logger.error("Project not found: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        } catch (Exception e) {
            logger.error("Error creating subtheme: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);}

        }

        @GetMapping
        public ResponseEntity<List<SubthemeDTO>> getSubthemes (@PathVariable("id") Long projectId){
            final List<Subtheme> subthemes = subthemeService.getSubtheme(projectId);

            final List<SubthemeDTO> subthemesDTOs = subthemes.stream()
                    .map(subtheme -> modelMapper.map(subtheme, SubthemeDTO.class))
                    .toList();
            return ResponseEntity.status(HttpStatus.OK).body(subthemesDTOs);
        }
    }
