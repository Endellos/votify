package com.example.votify.domain.session;

import jakarta.persistence.*;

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

    @Column(columnDefinition = "TEXT")
    private String text;

    public Notes(EducationLevel educationLevel, MartialStatus martialStatus, int age, String text) {
        this.educationLevel = educationLevel;
        this.martialStatus = martialStatus;
        this.age = age;
        this.text = text;
    }

    public Notes() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public EducationLevel getEducationLevel() {
        return educationLevel;
    }

    public void setEducationLevel(EducationLevel educationLevel) {
        this.educationLevel = educationLevel;
    }

    public MartialStatus getMartialStatus() {
        return martialStatus;
    }

    public void setMartialStatus(MartialStatus martialStatus) {
        this.martialStatus = martialStatus;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
