package com.wtn.agriculture.product.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.wtn.agriculture.product.model.ProductCategory;
public interface ProductCategoryRepository extends JpaRepository<ProductCategory,Long> { boolean existsByNameIgnoreCase(String name); }
