package com.example.votify.domain.idea;

import com.example.votify.domain.project.Subtheme;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class ContactInfo {
    @Id
    private String email;

    @OneToOne
    private Subtheme subtheme;


    public ContactInfo() {
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Subtheme getSubtheme() {
        return subtheme;
    }

    public void setSubtheme(Subtheme subtheme) {
        this.subtheme = subtheme;
    }
}
