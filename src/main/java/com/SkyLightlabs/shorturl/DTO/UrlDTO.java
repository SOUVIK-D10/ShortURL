package com.SkyLightlabs.shorturl.DTO;

import java.time.LocalDateTime;

public record UrlDTO(
    int id,
    String shortCode,
    LocalDateTime expiresAt,
    long clickCount,
    boolean active,
    boolean custom
) {
    
}
//'UrlDTO' [SELECT new com.SkyLightlabs.shorturl.DTO.UrlDTO(u.id, u.shortCode, u.expiresAt, u.clickCount, u.active, u.custom) 