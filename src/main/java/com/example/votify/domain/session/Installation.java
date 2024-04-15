package com.example.votify.domain.session;

import com.example.votify.domain.project.Flow;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Installation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    private String city;
    private String country;

    private InstallationLocation location;

    @ManyToMany
    private List<Flow> flows;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
