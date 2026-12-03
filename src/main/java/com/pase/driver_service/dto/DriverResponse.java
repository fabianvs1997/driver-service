package com.pase.driver_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.UUID;

@Schema(description = "A driver")
public record DriverResponse(UUID id, String name, String licenseNumber, boolean active) {
}