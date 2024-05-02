package com.example.votify.presentation.viewModels;

import com.example.votify.domain.session.Installation;
import com.example.votify.domain.session.InstallationLocation;
import jakarta.validation.constraints.NotNull;

public class InstallationViewModel {
    private Long id;
    @NotNull
    private String city;
    @NotNull
    private String country;
    @NotNull
    private String location;

    public InstallationViewModel(Long id, String city, String country, String location) {
        this.id = id;
        this.city = city;
        this.country = country;
        this.location = location;
    }

    public InstallationViewModel() {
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

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Installation toDomain() {
        final Installation domain = new Installation();
        domain.setCity(this.city);
        domain.setCountry(this.country);
        domain.setLocation(InstallationLocation.valueOf(this.location));
        return domain;
    }
}
