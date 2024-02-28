package com.example.votify.domain.project;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Theme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    @OneToMany
    private List<Subtheme> subthemes;

    public Theme(Long id, String name, String description, List<Subtheme> subthemes) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.subthemes = subthemes;
    }

    public Theme() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Subtheme> getSubthemes() {
        return subthemes;
    }

    public void setSubthemes(List<Subtheme> subthemes) {
        this.subthemes = subthemes;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
