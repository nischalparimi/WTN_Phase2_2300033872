package com.wtn.agriculture.product.model;

import java.time.Instant;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name="product_categories", uniqueConstraints=@UniqueConstraint(name="uk_product_categories_name", columnNames="name"))
public class ProductCategory {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false, length=80, unique=true) private String name;
    @Column(length=500) private String description;
    @Column(name="created_at", nullable=false, updatable=false) private Instant createdAt;
    protected ProductCategory() { }
    public ProductCategory(String name, String description, Instant now) { update(name, description); this.createdAt=now; }
    public void update(String name, String description) { this.name=name.trim(); this.description=description==null?null:description.trim(); }
    public Long getId(){return id;} public String getName(){return name;} public String getDescription(){return description;} public Instant getCreatedAt(){return createdAt;}
}
