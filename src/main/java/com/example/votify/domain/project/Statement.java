package com.example.votify.domain.project;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;


@Entity
public class Statement {
    @Id
    private Long id;

    private String statement;

    //url
    //only one photo and video??
    private String staticVisual;

    private String dynamicVisual;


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
