package com.example.votify.domain.ValueObjects;
import jakarta.persistence.Embeddable;

@Embeddable
public class Address {
    private String street;
    private String city;
    private String country;
    private String zip;
    private String nr;
    public Address() {
    }

    public Address(String street, String city, String country, String zip, String nr) {
        this.street = street;
        this.city = city;
        this.country = country;
        this.zip = zip;
        this.nr = nr;
    }

    public String getStreet() {
        return street;
    }

    public String getCity() {
        return city;
    }

    public String getCountry() {
        return country;
    }

    public String getZip() {
        return zip;
    }

    public String getNr() {
        return nr;
    }

    @Override
    public String toString() {
        return "Address{" +
                "street='" + street + '\'' +
                ", city='" + city + '\'' +
                ", country='" + country + '\'' +
                ", zip='" + zip + '\'' +
                ", nr='" + nr + '\'' +
                '}';
    }
}
