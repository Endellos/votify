package com.example.votify.domain.user;
public enum OrganizationType {
    SCHOOL,
    COLLEGE,
    UNIVERSITY,
    COMPANY,
    GOVERNMENT,
    NONPROFIT,
    GOVERNMENT_AGENCY,
    TECHNOLOGY,
    RND,
    OTHER;



    public static OrganizationType stringToOrganizationType(String value) {
        return switch (value.toUpperCase()) {
            case "SCHOOL" -> SCHOOL;
            case "COLLEGE" -> COLLEGE;
            case "UNIVERSITY" -> UNIVERSITY;
            case "COMPANY" -> COMPANY;
            case "GOVERNMENT" -> GOVERNMENT;
            case "NONPROFIT" -> NONPROFIT;
            case "GOVERNMENT_AGENCY" -> GOVERNMENT_AGENCY;
            case "TECHNOLOGY" -> TECHNOLOGY;
            case "RND" -> RND;
            default -> OTHER;
        };
    }
}
