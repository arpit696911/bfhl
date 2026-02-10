package com.arpit.bfhl.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class BfhlService {

    @Value("${gemini.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    // ---------------- Fibonacci ----------------
    public List<Integer> fibonacci(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Fibonacci cannot be negative");
        }

        List<Integer> result = new ArrayList<>();
        int a = 0, b = 1;

        for (int i = 0; i < n; i++) {
            result.add(a);
            int temp = a + b;
            a = b;
            b = temp;
        }

        return result;
    }

    // ---------------- Prime ----------------
    public List<Integer> filterPrimes(List<Integer> numbers) {
        List<Integer> primes = new ArrayList<>();

        for (int num : numbers) {
            if (isPrime(num)) {
                primes.add(num);
            }
        }

        return primes;
    }

    private boolean isPrime(int n) {
        if (n <= 1) return false;

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }

        return true;
    }

    // ---------------- HCF ----------------
    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    public int findHcf(List<Integer> numbers) {
        int result = numbers.get(0);

        for (int i = 1; i < numbers.size(); i++) {
            result = gcd(result, numbers.get(i));
        }

        return result;
    }

    // ---------------- LCM ----------------
    public int findLcm(List<Integer> numbers) {
        int result = numbers.get(0);

        for (int i = 1; i < numbers.size(); i++) {
            result = (result * numbers.get(i)) / gcd(result, numbers.get(i));
        }

        return result;
    }

    // ---------------- AI using Gemini 2.5 Flash ----------------
    public String askAI(String question) {

        try {

            String url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=" + apiKey;

            Map<String, Object> body = Map.of(
                "contents", List.of(
                    Map.of(
                        "role", "user",
                        "parts", List.of(
                            Map.of("text", question)
                        )
                    )
                )
            );

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);

            ResponseEntity<Map> response = restTemplate.exchange(
                url,
                HttpMethod.POST,
                entity,
                Map.class
            );

            Map<?, ?> responseBody = response.getBody();

            if (responseBody == null) {
                return "Unknown";
            }

            List<?> candidates = (List<?>) responseBody.get("candidates");

            if (candidates == null || candidates.isEmpty()) {
                return "Unknown";
            }

            Map<?, ?> firstCandidate = (Map<?, ?>) candidates.get(0);
            Map<?, ?> content = (Map<?, ?>) firstCandidate.get("content");

            if (content == null) {
                return "Unknown";
            }

            List<?> parts = (List<?>) content.get("parts");

            if (parts == null || parts.isEmpty()) {
                return "Unknown";
            }

            Map<?, ?> textPart = (Map<?, ?>) parts.get(0);

            if (textPart.get("text") == null) {
                return "Unknown";
            }

            String fullAnswer = textPart.get("text").toString();

            // Extract word after "is"
            String[] words = fullAnswer.split("\\s+");

            for (int i = 0; i < words.length - 1; i++) {
                if (words[i].equalsIgnoreCase("is")) {
                    return words[i + 1].replaceAll("[^a-zA-Z]", "");
                }
            }

            // Fallback
            return words[0].replaceAll("[^a-zA-Z]", "");

        } catch (Exception e) {
            return "Unknown";
        }
    }
}
