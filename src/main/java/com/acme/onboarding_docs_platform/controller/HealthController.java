package com.acme.onboarding_docs_platform.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/health")
public class HealthController {

  @GetMapping
  public ResponseEntity<Map<String, Object>> health() {
    return ResponseEntity.ok(Map.of(
      "status", "UP",
      "timestamp", Instant.now().toString()
    ));
  }
}
