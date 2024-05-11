package com.example.votify.domain.idea;

import com.example.votify.domain.project.Subtheme;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class ContactInfo {
    @Id
    private String email;



    @OneToMany(mappedBy = "contactInfo")
    @JsonIgnoreProperties(value = "contactInfo")
    private List<Proposal> proposals;

    public ContactInfo() {
    }

    public ContactInfo(String email) {
        this.email = email;
    }

    // why OneToOne ??
//    @OneToOne
//    private Subtheme subtheme;


    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "ContactInfo{" +
                "email='" + email + '\'' +
                '}';
    }

}
