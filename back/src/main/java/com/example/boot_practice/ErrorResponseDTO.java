package com.example.boot_practice;

public record ErrorResponseDTO(
    String errorCode,
    String message
) {
}
