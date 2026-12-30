package com.wtn.agriculture.farmer.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.wtn.agriculture.farmer.model.FarmerProfile;

public interface FarmerProfileRepository extends JpaRepository<FarmerProfile, Long> {
    Optional<FarmerProfile> findByUserId(Long userId);
    boolean existsByUserId(Long userId);
}
