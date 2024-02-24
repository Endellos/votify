package com.example.votify.domain.user;


//import com.example.domain.ValueObjects.Address;
import jakarta.persistence.*;

@Entity
public class Organization {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;

//    @Embedded
//    private Address location;

    public Organization() {
    }
}
