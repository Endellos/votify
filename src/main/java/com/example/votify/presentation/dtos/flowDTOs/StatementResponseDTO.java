package com.example.votify.presentation.dtos.flowDTOs;

public class StatementResponseDTO {


    private Long id;

    private String statement;
    private String staticVisual;

    private String dynamicVisual;

    public StatementResponseDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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
