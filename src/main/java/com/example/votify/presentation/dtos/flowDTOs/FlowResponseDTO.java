package com.example.votify.presentation.dtos.flowDTOs;

import com.example.votify.domain.project.Flow;
import com.example.votify.domain.project.FlowType;
import com.example.votify.domain.project.Notes;
import com.example.votify.domain.project.Statement;
import jakarta.validation.Valid;

import java.util.List;



public class FlowResponseDTO {

    private Long id;
    private String flowType;
    private Statement statement;
    private List<Notes> notes;
    private String name;


    public FlowResponseDTO() {
    }
    public FlowResponseDTO(Flow flow) {
        this.id = flow.getId();
        this.flowType = flow.getFlowType().toString();
        this.statement = flow.getStatement();
        this.name = flow.getName();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFlowType() {
        return flowType;
    }

    public void setFlowType(String flowType) {
        this.flowType = flowType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Statement getStatement() {
        return statement;
    }

    public void setStatement(Statement statement) {
        this.statement = statement;
    }

    public List<Notes> getNotes() {
        return notes;
    }

    public void setNotes(List<Notes> notes) {
        this.notes = notes;
    }
}
