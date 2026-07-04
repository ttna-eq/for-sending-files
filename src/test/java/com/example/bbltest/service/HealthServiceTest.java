package com.example.bbltest.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.bbltest.model.HealthResponse;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import org.junit.jupiter.api.Test;

class HealthServiceTest {

    @Test
    void getHealthReturnsStatusAndTimestamp() {
        Clock fixedClock = Clock.fixed(Instant.parse("2026-07-04T00:00:00Z"), ZoneOffset.UTC);
        HealthService healthService = new HealthService(fixedClock);

        HealthResponse response = healthService.getHealth();

        assertThat(response.status()).isEqualTo("ok");
        assertThat(response.timestamp()).isEqualTo("2026-07-04T00:00:00Z");
    }
}
