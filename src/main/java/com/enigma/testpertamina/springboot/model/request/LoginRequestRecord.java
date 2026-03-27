package com.enigma.testpertamina.springboot.model.request;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Request payload untuk login")
public record LoginRequestRecord(
        @Schema(description = "Username untuk login", example = "admin", required = true)
        String username,
        @Schema(description = "Password untuk login", example = "admin", required = true)
        String password) {
}
