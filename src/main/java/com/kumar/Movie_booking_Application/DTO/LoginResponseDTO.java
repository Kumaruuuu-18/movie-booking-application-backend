package com.kumar.Movie_booking_Application.DTO;

import java.util.Set;

import lombok.Data;

@Data
public class LoginResponseDTO {
    private String username;
    private String jwtToken;
    private Set<String> roles;
}
