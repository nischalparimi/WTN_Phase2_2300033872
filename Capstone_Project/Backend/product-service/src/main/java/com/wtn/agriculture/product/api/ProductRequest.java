package com.wtn.agriculture.product.api;
import java.math.BigDecimal;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
public record ProductRequest(
        Long farmerId,
        @NotNull @Positive Long categoryId,
        @NotBlank @Size(max=160) String name,
        @NotBlank @Size(max=2000) String description,
        @NotNull @DecimalMin("0.01") @Digits(integer=10,fraction=2) BigDecimal price,
        @NotBlank @Size(max=24) String unit,
        @NotBlank @Size(max=40) String sku) { }
