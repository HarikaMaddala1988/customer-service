package com.example.customerservice.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Unit tests for {@link HealthService}.
 */
class HealthServiceTest {

    private HealthService healthService;

    @BeforeEach
    void setUp() {
        healthService = new HealthService();
    }

    @Test
    void getStatus_returnsHealthyString() {
        String status = healthService.getStatus();
        assertThat(status).isEqualTo("healthy");
    }

    @Test
    void getStatus_equalsStatusConstant() {
        assertThat(healthService.getStatus()).isEqualTo(HealthService.STATUS);
    }

    @Test
    void getStatus_isNotNullOrBlank() {
        String status = healthService.getStatus();
        assertThat(status).isNotNull().isNotBlank();
    }
}
