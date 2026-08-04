package com.shubham.SpringDataJPAEx.dto;

import com.shubham.SpringDataJPAEx.aspect.CodingShuttleEmail;
import jakarta.validation.constraints.NotBlank;

public class UserRegistrationDto {

    @NotBlank(message = "Username is required")
    private String username;

    // Example A: Regular email check (accepts any valid domain)
    @CodingShuttleEmail(message = "Please provide a valid personal email")
    private String personalEmail;

    // Example B: Restricted check using our new custom field
    @CodingShuttleEmail(
            allowedDomains = {"company.com", "corporate.org"},
            message = "Only corporate emails (company.com, corporate.org) are permitted"
    )
    private String workEmail;

    // Getters and Setters omitted for brevity
}
