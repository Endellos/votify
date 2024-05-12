//package com.example.votify.presentation.dtos.projectDTOs;
//
//import com.example.votify.domain.project.Statement;
//
//public class StatementDTO {
//    private Long id;
//    private String statement;
//    private Long flowId;
//
//    public StatementDTO() {
//    }
//
//    public StatementDTO(Long id, String statement, Long flowId) {
//        this.id = id;
//        this.statement = statement;
//        this.flowId = flowId;
//    }
//
//    public Long getId() {
//        return id;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public String getStatement() {
//        return statement;
//    }
//
//    public void setStatement(String statement) {
//        this.statement = statement;
//    }
//
//    public Long getFlowId() {
//        return flowId;
//    }
//
//    public void setFlowId(Long flowId) {
//        this.flowId = flowId;
//    }
//
//    public static StatementDTO fromEntity(Statement statement) {
//        return new StatementDTO(
//                statement.getId(),
//                statement.getStatement(),
//                statement.getFlow() != null ? statement.getFlow().getId() : null
//        );
//    }
//}
