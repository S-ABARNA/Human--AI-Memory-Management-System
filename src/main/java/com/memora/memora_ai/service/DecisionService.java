package com.memora.memora_ai.service;

import com.memora.memora_ai.model.Decision;
import com.memora.memora_ai.repository.DecisionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DecisionService {

    private final DecisionRepository decisionRepository;

    public DecisionService(DecisionRepository decisionRepository) {
        this.decisionRepository = decisionRepository;
    }

    // Store a decision (only when user agrees)
    public Decision saveDecision(Decision decision) {
        return decisionRepository.save(decision);
    }

    // Fetch past decisions relevant to a category
    public List<Decision> getRelevantDecisions(String userId, String category) {
        return decisionRepository.findByUserIdAndCategory(userId, category);
    }
}

