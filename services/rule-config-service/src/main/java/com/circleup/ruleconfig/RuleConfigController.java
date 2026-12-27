package com.circleup.ruleconfig;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class RuleConfigController {

    private int minGroupSize = 2;
    private int maxGroupSize = 500;
    private int maxImageMB = 5;
    private int maxCallUsers = 8;
    private Integer minAge = null;
    private Integer maxAge = null;

    @GetMapping("/health")
    public ResponseEntity<?> health() {
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("status", "ok"));
    }

    @GetMapping("/api/rules")
    public Map<String, Integer> getRules() {
        return currentRules();
    }

    @PutMapping("/api/rules")
    public ResponseEntity<?> updateRules(@RequestBody Map<String, Integer> body) {
        Integer newMinAge = body.get("minAge");
        Integer newMaxAge = body.get("maxAge");
        if (newMinAge <= 0||newMaxAge <= 0||newMinAge==null||newMaxAge==null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", "Age can't be null or negative"));
        }
        if (newMinAge > newMaxAge) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", "minAge cannot be greater than maxAge"));
        }
        minAge = newMinAge;
        maxAge = newMaxAge;

        return ResponseEntity.ok(currentRules());
    }

    private Map<String, Integer> currentRules() {
        return Map.of(
                "minGroupSize", minGroupSize,
                "maxGroupSize", maxGroupSize,
                "minAge", minAge,
                "maxAge", maxAge,
                "maxImageMB", maxImageMB,
                "maxCallUsers", maxCallUsers
        );
    }
}