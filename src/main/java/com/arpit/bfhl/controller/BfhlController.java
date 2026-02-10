package com.arpit.bfhl.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.arpit.bfhl.model.ApiResponse;
import com.arpit.bfhl.model.BfhlRequest;
import com.arpit.bfhl.service.BfhlService;

@RestController
@RequestMapping("/bfhl")
public class BfhlController {

    private static final String EMAIL = "arpit1790.be23@chitkara.edu.in";
    private final BfhlService service;

    public BfhlController(BfhlService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ApiResponse> process(@RequestBody BfhlRequest request) {
        try {
            // 1. Validation Logic
            int count = 0;
            if (request.getFibonacci() != null) count++;
            if (request.getPrime() != null) count++;
            if (request.getLcm() != null) count++;
            if (request.getHcf() != null) count++;
            if (request.getAI() != null) count++;

            if (count != 1) {
                return ResponseEntity.badRequest()
                        .body(new ApiResponse(false, EMAIL, "Exactly one key required"));
            }

            // 2. Execution Logic
            Object result;
            if (request.getFibonacci() != null) {
                result = service.fibonacci(request.getFibonacci());
            } else if (request.getPrime() != null) {
                result = service.filterPrimes(request.getPrime());
            } else if (request.getLcm() != null) {
                result = service.findLcm(request.getLcm());
            } else if (request.getHcf() != null) {
                result = service.findHcf(request.getHcf());
            } else {
                // AI call can throw RestClientException if the API is down or Model is wrong
                result = service.askAI(request.getAI());
            }

            return ResponseEntity.ok(new ApiResponse(true, EMAIL, result));

        } catch (IllegalArgumentException e) {
            // Catching issues like negative Fibonacci numbers
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, EMAIL, e.getMessage()));
        } catch (Exception e) {
            // Catching AI API errors or unexpected runtime issues
            return ResponseEntity.status(500)
                    .body(new ApiResponse(false, EMAIL, "Internal Server Error: " + e.getMessage()));
        }
    }
}