package com.example.bbltest.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "Status", description = "Server status endpoint")
public class ApiStatusController {

    @GetMapping("/")
    @Operation(summary = "Get server status")
    public Map<String, String> status() {
        return Map.of("status", "users API server is running");
    }
}
