package com.wtn.agriculture.product.api;
import java.math.BigDecimal;
import java.time.Instant;
import com.wtn.agriculture.product.model.Product;
public record ProductResponse(Long id,Long farmerId,Long categoryId,String categoryName,String name,String description,
                              BigDecimal price,String unit,String sku,boolean hasImage,String imageMediaType,
                              Instant createdAt,Instant updatedAt) {
    public static ProductResponse from(Product p){return new ProductResponse(p.getId(),p.getFarmerId(),p.getCategory().getId(),p.getCategory().getName(),p.getName(),p.getDescription(),p.getPrice(),p.getUnit(),p.getSku(),p.getImageMediaType()!=null,p.getImageMediaType(),p.getCreatedAt(),p.getUpdatedAt());}
}
