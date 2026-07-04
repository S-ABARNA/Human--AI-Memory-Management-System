package com.memora.memora_ai.service;

import org.springframework.stereotype.Service;

@Service
public class AIService {

    private final LocalLLMService localLLMService;

    public AIService(LocalLLMService localLLMService) {
        this.localLLMService = localLLMService;
    }

    // FACT MODE
    public String normalResponse(String question) {
    String q = question.toLowerCase().trim();

    // Short greeting responses (NO LLM explanation)
    if (q.matches("hi|hello|hey")) {
        return "Hi! 👋 How can I help you today?";
    }

    if (q.matches("thanks|thank you")) {
        return "You're welcome! 😊";
    }

    if (q.matches("bye|goodbye")) {
        return "Goodbye! 👋";
    }

    // For everything else, use LLM normally
    return localLLMService.chat(
            "Answer clearly and concisely:\n" + question
    );
}

    // SUGGESTION MODE
    public String suggestionResponse(String question) {
        return localLLMService.chat(
                "Give multiple clear options:\n" + question
        );
    }

    // MEMORY MODE
    public String personalizedResponse(String reason, String question) {
        return localLLMService.chat(
                """
                The user previously made a decision for this reason:
                "%s"

                Use this context to give better advice.

                Question:
                %s
                """.formatted(reason, question)
        );
    }
}
