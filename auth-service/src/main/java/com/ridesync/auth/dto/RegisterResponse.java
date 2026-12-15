package com.ridesync.auth.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class RegisterResponse {

    private UUID id;
    private String fullName;
    private String email;
    private String message;
}