package io.github.jsantanadsx.football_api.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    record HealthStatus(String status, String message) {}

    @GetMapping("/")
    public HealthStatus healthCheck() {
        return new HealthStatus("OK", "API is running");
    }
}
