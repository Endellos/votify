package be.kdg.votify.domain.project;

import jakarta.persistence.*;

//Facilitator notes
//possibly add creation time?
@Entity
public class Notes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
   private EducationLevel educationLevel;
    @Enumerated(EnumType.STRING)
    private MaritalStatus maritalStatus;

    private int age;
    private String text;


}
