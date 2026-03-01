package com.SkyLightlabs.shorturl.DTO;

import java.time.LocalDateTime;

import jakarta.validation.constraints.*;

public record URLTransferDTO(

    @Positive(message = "ID must be a positive number")
    int id,

    @NotBlank(message = "URL cannot be empty")
    @Pattern(
        regexp = "^(https?://).+",
        message = "URL must start with http:// or https://"
    )
    @Size(max = 2048, message = "URL too long (max 2048 characters)")
    String longUrl,

    @Pattern(
    regexp = "^-[a-zA-Z0-9_]{2,19}$",
    message = "Custom code must start with # and be 3-20 characters including # (letters, numbers, _ or -)"
    )
    String shortCode,

    LocalDateTime createdAt,

    @Future(message = "Expiration must be in the future")
    LocalDateTime expiresAt,

    boolean active,

    boolean custom

) {}
