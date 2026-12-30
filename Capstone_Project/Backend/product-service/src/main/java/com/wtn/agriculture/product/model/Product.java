package com.wtn.agriculture.product.model;

import java.math.BigDecimal;
import java.time.Instant;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name="products", uniqueConstraints=@UniqueConstraint(name="uk_products_farmer_sku", columnNames={"farmer_id","sku"}))
public class Product {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(name="farmer_id", nullable=false) private Long farmerId;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="category_id", nullable=false) private ProductCategory category;
    @Column(nullable=false, length=160) private String name;
    @Column(nullable=false, length=2000) private String description;
    @Column(nullable=false, precision=12, scale=2) private BigDecimal price;
    @Column(nullable=false, length=24) private String unit;
    @Column(nullable=false, length=40) private String sku;
    @Column(name="image_media_type", length=32) private String imageMediaType;
    @Basic(fetch=FetchType.LAZY) @Column(name="image_data", columnDefinition="MEDIUMBLOB") private byte[] imageData;
    @Column(name="created_at", nullable=false, updatable=false) private Instant createdAt;
    @Column(name="updated_at", nullable=false) private Instant updatedAt;
    protected Product() { }
    public Product(Long farmerId, ProductCategory category, String name, String description, BigDecimal price, String unit, String sku, Instant now) {
        this.farmerId=farmerId; this.category=category; this.createdAt=now; update(category,name,description,price,unit,sku,now);
    }
    public void update(ProductCategory category, String name, String description, BigDecimal price, String unit, String sku, Instant now) {
        this.category=category; this.name=name.trim(); this.description=description.trim(); this.price=price; this.unit=unit.trim(); this.sku=sku.trim(); this.updatedAt=now;
    }
    public void setImage(String mediaType, byte[] data, Instant now) { this.imageMediaType=mediaType; this.imageData=data.clone(); this.updatedAt=now; }
    public Long getId(){return id;} public Long getFarmerId(){return farmerId;} public ProductCategory getCategory(){return category;}
    public String getName(){return name;} public String getDescription(){return description;} public BigDecimal getPrice(){return price;}
    public String getUnit(){return unit;} public String getSku(){return sku;} public String getImageMediaType(){return imageMediaType;}
    public byte[] getImageData(){return imageData==null?null:imageData.clone();} public Instant getCreatedAt(){return createdAt;} public Instant getUpdatedAt(){return updatedAt;}
}
