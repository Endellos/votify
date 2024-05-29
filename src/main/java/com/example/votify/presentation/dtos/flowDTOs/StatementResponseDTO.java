package com.example.votify.presentation.dtos.flowDTOs;

public class StatementResponseDTO {


    private Long id;

    private String statement;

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

}
