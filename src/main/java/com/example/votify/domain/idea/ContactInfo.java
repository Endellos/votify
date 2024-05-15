package com.example.votify.domain.idea;

import com.example.votify.domain.project.Subtheme;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class ContactInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;

    @ManyToOne
    private Subtheme subtheme;

    public ContactInfo(String email, Subtheme subtheme) {
        this.email = email;
        this.subtheme = subtheme;
    }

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
