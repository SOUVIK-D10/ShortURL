package com.SkyLightlabs.shorturl.DTO;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public record URLAssignerDTO(

    @NotBlank(message = "URL cannot be empty")
    @Pattern(
        regexp = "^(https?://).+",
        message = "URL must start with http:// or https://"
    )
    String url,

    @Pattern(
    regexp = "^-[a-zA-Z0-9_]{2,19}$",
    message = "Custom code must start with # and be 3-20 characters including # (letters, numbers, _ or -)"
    )
    String customCode,

    @Future(message = "Expiration must be in the future")
    LocalDateTime expiration

) {}