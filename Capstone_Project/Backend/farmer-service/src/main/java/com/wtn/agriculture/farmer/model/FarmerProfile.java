package com.wtn.agriculture.farmer.model;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "farmer_profiles", uniqueConstraints = @UniqueConstraint(name = "uk_farmer_profiles_user", columnNames = "user_id"))
public class FarmerProfile {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "user_id", nullable = false, unique = true)
    private Long userId;
    @Column(name = "farm_name", nullable = false, length = 120)
    private String farmName;
    @Column(nullable = false, length = 100)
    private String location;
    @Column(nullable = false, length = 300)
    private String address;
    @Column(nullable = false, length = 32)
    private String contact;
    @Column(length = 2000)
    private String description;
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected FarmerProfile() { }

    public FarmerProfile(Long userId, String farmName, String location, String address, String contact,
                         String description, Instant now) {
        this.userId = userId;
        update(farmName, location, address, contact, description, now);
        this.createdAt = now;
    }

    public void update(String farmName, String location, String address, String contact, String description, Instant now) {
        this.farmName = farmName.trim();
        this.location = location.trim();
        this.address = address.trim();
        this.contact = contact.trim();
        this.description = description == null ? null : description.trim();
        this.updatedAt = now;
    }

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public String getFarmName() { return farmName; }
    public String getLocation() { return location; }
    public String getAddress() { return address; }
    public String getContact() { return contact; }
    public String getDescription() { return description; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
}
