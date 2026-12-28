package com.wipro.advancedjpa.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

public record StudentRegistrationRequest(
        @NotBlank String studentName,
        @Email @NotBlank String email,
        @Min(0) @Max(100) int marks,
        @NotBlank String departmentName,
        @NotBlank String street,
        @NotBlank String city,
        @NotBlank String postalCode,
        List<String> courses) { }
