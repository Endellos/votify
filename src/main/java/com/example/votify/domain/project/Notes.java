package com.example.votify.domain.project;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

//Facilitator notes
//possibly add creation time?
@Entity
public class Notes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
   private EducationLevel educationLevel;
    private MartialStatus martialStatus;

    private int age;
    private String text;


}
