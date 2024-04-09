package com.example.votify.presentation.dtos.flowDTOs;

import com.example.votify.domain.project.FlowType;
import com.example.votify.domain.project.Notes;
import com.example.votify.domain.project.Statement;
import jakarta.validation.Valid;

import java.util.List;



public class FlowResponseDTO {

    private Long id;
    private FlowType flowType;
    private Statement statement;
    private List<Notes> notes;
    private String subtheme;

    public FlowResponseDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public FlowType getFlowType() {
        return flowType;
    }

    public void setFlowType(FlowType flowType) {
        this.flowType = flowType;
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
