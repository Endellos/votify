package com.example.votify.presentation.dtos.flowDTOs;

import jakarta.persistence.Id;

public class NewStatementRequestDTO {

    private String statement;
    private String staticVisual;

    private String dynamicVisual;

    public String getStatement() {
        return statement;
    }

    public void setStatement(String statement) {
        this.statement = statement;
    }

    public String getStaticVisual() {
        return staticVisual;
    }

    public void setStaticVisual(String staticVisual) {
        this.staticVisual = staticVisual;
    }

    public String getDynamicVisual() {
        return dynamicVisual;
    }

    public void setDynamicVisual(String dynamicVisual) {
        this.dynamicVisual = dynamicVisual;
    }
}
