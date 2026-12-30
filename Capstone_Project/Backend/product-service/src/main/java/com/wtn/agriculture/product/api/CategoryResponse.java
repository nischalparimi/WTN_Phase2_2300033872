package com.wtn.agriculture.product.api;
import java.time.Instant;
import com.wtn.agriculture.product.model.ProductCategory;
public record CategoryResponse(Long id,String name,String description,Instant createdAt) {
    public static CategoryResponse from(ProductCategory c){return new CategoryResponse(c.getId(),c.getName(),c.getDescription(),c.getCreatedAt());}
}
