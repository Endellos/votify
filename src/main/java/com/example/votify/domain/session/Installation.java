package com.example.votify.domain.session;

import com.example.votify.domain.project.Flow;
import com.example.votify.domain.user.Organization;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Installation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "organization_id")
    private Organization organization;

    private String city;
    private String country;

    @Enumerated(EnumType.STRING)
    private InstallationLocation location;

    @ManyToMany
    private List<Flow> flows;

    public Organization getOrganization() {
        return organization;
    }

    public void setOrganization(Organization organization) {
        this.organization = organization;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public InstallationLocation getLocation() {
        return location;
    }

    public void setLocation(InstallationLocation location) {
        this.location = location;
    }

    public List<Flow> getFlows() {
        return flows;
    }

    @Override
    public String toString() {
        return "Installation{" +
                "id=" + id +
                ", organization=" + organization +
                ", city='" + city + '\'' +
                ", country='" + country + '\'' +
                ", location=" + location +
                ", flows=" + flows +
                '}';
    }
}
