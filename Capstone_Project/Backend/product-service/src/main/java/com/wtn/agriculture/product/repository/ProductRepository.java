package com.wtn.agriculture.product.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import com.wtn.agriculture.product.model.Product;
public interface ProductRepository extends JpaRepository<Product,Long>, JpaSpecificationExecutor<Product> { }
