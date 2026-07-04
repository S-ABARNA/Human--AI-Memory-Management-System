package com.memora.memora_ai.service;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Service
public class LocalLLMService {

    private final WebClient webClient;

    public LocalLLMService() {
        this.webClient = WebClient.builder()
                .baseUrl("http://localhost:11434")
                .build();
    }

    public String chat(String prompt) {

        Map<String, Object> body = Map.of(
                "model", "phi3:mini",
                "prompt", prompt,
                "stream", false
        );

        try {
            Map response = webClient.post()
                    .uri("/api/generate")
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(body)
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();

            return response.get("response").toString();

        } catch (Exception e) {
            return "⚠️ Local AI error: " + e.getMessage();
        }
    }
}
