package com.example.votify.domain.session;

/**
 * this class describing the association between the installation and the associated with an organization.
 * if an installation has the location of a school, university, company, hospital, library, sports center, or other.
 */
public enum InstallationLocation {
    SCHOOL("School"),
    UNIVERSITY("University"),
    COMPANY("Company"),
   HOSPITAL("Hospital"),
    LIBRARY("Library"),
    SPORTS_CENTER("Sports Center"),
    OTHER("Other");

    InstallationLocation(String name) {
    }

}