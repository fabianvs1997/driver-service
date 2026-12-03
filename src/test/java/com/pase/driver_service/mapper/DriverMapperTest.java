package com.pase.driver_service.mapper;

import com.pase.driver_service.dto.DriverCreateRequest;
import com.pase.driver_service.dto.DriverResponse;
import com.pase.driver_service.entity.Driver;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class DriverMapperTest {

    private final DriverMapper mapper = Mappers.getMapper(DriverMapper.class);

    @Test
    void activeDefaultsToTrueWhenOmitted() {
        Driver driver = mapper.toEntity(new DriverCreateRequest("Ana", "LIC-12345", null));

        assertThat(driver.isActive()).isTrue();
        assertThat(driver.getName()).isEqualTo("Ana");
        assertThat(driver.getLicenseNumber()).isEqualTo("LIC-12345");
        assertThat(driver.getId()).isNull();
    }

    @Test
    void respectsExplicitInactiveFlag() {
        assertThat(mapper.toEntity(new DriverCreateRequest("Ana", "LIC-12345", false)).isActive()).isFalse();
    }

    @Test
    void mapsDriverToResponse() {
        Driver driver = new Driver("Ana", "LIC-12345", true);
        driver.setId(UUID.randomUUID());

        assertThat(mapper.toResponse(driver))
                .isEqualTo(new DriverResponse(driver.getId(), "Ana", "LIC-12345", true));
    }

    @Test
    void nullInputsMapToNull() {
        assertThat(mapper.toEntity(null)).isNull();
        assertThat(mapper.toResponse(null)).isNull();
    }
}
