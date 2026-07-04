package com.memora.memora_ai.controller;

import com.memora.memora_ai.model.Decision;
import com.memora.memora_ai.service.AIService;
import com.memora.memora_ai.service.DecisionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin("*")
public class ChatController {

    private final DecisionService decisionService;
    private final AIService aiService;

    public ChatController(DecisionService decisionService, AIService aiService) {
        this.decisionService = decisionService;
        this.aiService = aiService;
    }

    @PostMapping("/ask")
    public String ask(
            @RequestParam String userId,
            @RequestParam String category,
            @RequestBody String question
    ) {

        // 1️⃣ FACT QUESTIONS → normal ChatGPT
        if (isFactQuestion(question)) {
            return aiService.normalResponse(question);
        }

        // 2️⃣ SUGGESTION QUESTIONS
        List<Decision> pastDecisions =
                decisionService.getRelevantDecisions(userId, category);

        if (pastDecisions.isEmpty()) {
            return aiService.suggestionResponse(question);
        }

        // 3️⃣ PERSONALIZED RESPONSE USING MEMORY
        return aiService.personalizedResponse(
                pastDecisions.get(0).getReason(),
                question
        );
    }

    @PostMapping("/decision")
public String saveDecision(@RequestBody Decision decision) {
    decisionService.saveDecision(decision);
    return "✅ Decision saved successfully. I’ll remember this for future suggestions.";
}

    // Simple heuristic for now
    private boolean isFactQuestion(String q) {
    String question = q.toLowerCase().trim();

    // Greetings & casual chat
    if (question.matches("hi|hello|hey|thanks|thank you|ok|okay|bye")) {
        return true;
    }

    // Factual questions
    return question.startsWith("what")
            || question.startsWith("who")
            || question.startsWith("when")
            || question.startsWith("where")
            || question.startsWith("how");
}
}
