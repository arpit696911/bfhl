package com.arpit.bfhl.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.arpit.bfhl.model.ApiResponse;

@RestController
public class HealthController {

	private static final String EMAIL = "arpit1790.be23@chitkara.edu.in";


    @GetMapping("/health")
    public ResponseEntity<ApiResponse> health() {
        return ResponseEntity.ok(
                new ApiResponse(true, EMAIL)
        );
    }
}
