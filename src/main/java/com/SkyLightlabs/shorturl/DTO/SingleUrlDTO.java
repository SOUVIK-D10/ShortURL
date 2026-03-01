package com.SkyLightlabs.shorturl.DTO;

import java.time.LocalDateTime;

public record SingleUrlDTO(
    int id,
    String longUrl,
    String shortCode,
    LocalDateTime createdAt,
    LocalDateTime expiresAt,
    long clickCount,
    boolean active,
    boolean custom
) {
    
}
