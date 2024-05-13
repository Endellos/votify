package com.example.votify.domain.idea;

import com.example.votify.domain.project.Subtheme;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;

import java.util.List;

@Entity
public class ContactInfo {
    @Id
    private String email;


    @OneToOne
    private Subtheme subtheme;
}
