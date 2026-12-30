package com.wtn.agriculture.farmer.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record FarmerProfileRequest(
        @NotBlank @Size(max = 120) String farmName,
        @NotBlank @Size(max = 100) String location,
        @NotBlank @Size(max = 300) String address,
        @NotBlank @Pattern(regexp = "[+0-9() .-]{7,32}") String contact,
        @Size(max = 2000) String description) { }
