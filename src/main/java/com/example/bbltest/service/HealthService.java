package com.example.bbltest.service;

import com.example.bbltest.model.HealthResponse;
import java.time.Clock;
import java.time.Instant;
import org.springframework.stereotype.Service;

@Service
public class HealthService {

    private final Clock clock;

    public HealthService() {
        this(Clock.systemUTC());
    }

    HealthService(Clock clock) {
        this.clock = clock;
    }

    public HealthResponse getHealth() {
        Instant now = Instant.now(clock);
        return new HealthResponse("ok", now.toString());
    }
}
