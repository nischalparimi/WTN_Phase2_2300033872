package com.wtn.agriculture.farmer.api;

import java.time.Instant;
import com.wtn.agriculture.farmer.model.FarmerProfile;

public record FarmerProfileResponse(Long id, Long userId, String farmName, String location,
                                    String address, String contact, String description,
                                    Instant createdAt, Instant updatedAt) {
    public static FarmerProfileResponse from(FarmerProfile profile) {
        return new FarmerProfileResponse(profile.getId(), profile.getUserId(), profile.getFarmName(),
                profile.getLocation(), profile.getAddress(), profile.getContact(), profile.getDescription(),
                profile.getCreatedAt(), profile.getUpdatedAt());
    }
}
