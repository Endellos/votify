package com.example.votify.domain.session;
import jakarta.persistence.*;


/**
 * this object is basically2 facilitator notes associated with an interaction session.
 * Includes details such as education level, marital status, age, and text.
 */


@Entity
public class Notes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
   private EducationLevel educationLevel;
    private MaritalStatus maritalStatus;

    private int age;

    @Column(columnDefinition = "TEXT")
    private String text;

    public Notes(EducationLevel educationLevel, MaritalStatus maritalStatus, int age, String text) {
        this.educationLevel = educationLevel;
        this.maritalStatus = maritalStatus;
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

    public MaritalStatus getMaritalStatus() {
        return maritalStatus;
    }

    public void setMaritalStatus(MaritalStatus maritalStatus) {
        this.maritalStatus = maritalStatus;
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
