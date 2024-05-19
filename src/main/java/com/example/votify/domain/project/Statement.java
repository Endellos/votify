package com.example.votify.domain.project;


import jakarta.persistence.*;
/**
 * The Statement class represents a statement entity within the Votify application.
 * It includes attributes such as the statement's content and its relationship with a flow.
 * a statemtn is an optional informative piece of information that user will see between the questions as s pop up
 * it provides more information about the subtheme or the flow
 */

@Entity
public class Statement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "statement_content")
    private String statement;
    @OneToOne(cascade = CascadeType.ALL)
    private Flow flow;


    public Statement() {
    }

    public Statement(String statement) {
        this.statement = statement;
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

    public Flow getFlow() {
        return flow;
    }

    public void setFlow(Flow flow) {
        this.flow = flow;
    }
}
