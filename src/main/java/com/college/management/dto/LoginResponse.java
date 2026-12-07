package com.college.management.dto;

public record LoginResponse(
        String token,
        String tokenType,
        String username
) { }