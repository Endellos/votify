package com.example.votify.domain.session;

import com.example.votify.presentation.viewModels.InstallationViewModel;
import com.example.votify.domain.user.Organization;
import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.util.List;
/**
 * this class is representation of the installation associated with an organization.
 * Includes details such as city, country, location, and related interaction sessions and installation flows.
 */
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

    @OneToMany(mappedBy = "installation", orphanRemoval = true)
    private List<InteractionSession> interactionSessions;


    @Enumerated(EnumType.STRING)
    private InstallationLocation location;

    @OneToMany(mappedBy = "installation", orphanRemoval = true)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private List<InstallationFlow> installationFlows;

    public List<InstallationFlow> getInstallationFlows() {
        return installationFlows;
    }

    public void setInstallationFlows(List<InstallationFlow> installationFlows) {
        this.installationFlows = installationFlows;
    }

    public Organization getOrganization() {
        return organization;
    }

    public void setOrganization(Organization organization) {
        this.organization = organization;
    }

    public List<InteractionSession> getInteractionSessions() {
        return interactionSessions;
    }

    public void setInteractionSessions(List<InteractionSession> interactionSessions) {
        this.interactionSessions = interactionSessions;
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

    public InstallationViewModel fromDomain() {
        return new InstallationViewModel(this.id, this.city, this.country, this.location.name());
    }
}
