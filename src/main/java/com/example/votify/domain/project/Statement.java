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

}
