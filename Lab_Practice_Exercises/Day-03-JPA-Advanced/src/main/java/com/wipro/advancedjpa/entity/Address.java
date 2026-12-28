package com.wipro.advancedjpa.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Address {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long addressId;
    private String street;
    private String city;
    private String postalCode;
    @JsonIgnore
    @OneToOne(mappedBy = "address")
    private Student student;

    protected Address() { }
    public Address(String street, String city, String postalCode) {
        this.street = street; this.city = city; this.postalCode = postalCode;
    }
    public Long getAddressId() { return addressId; }
    public String getStreet() { return street; }
    public String getCity() { return city; }
    public String getPostalCode() { return postalCode; }
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
}
