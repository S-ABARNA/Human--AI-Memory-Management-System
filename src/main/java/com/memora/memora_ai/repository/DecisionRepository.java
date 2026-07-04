package com.memora.memora_ai.repository;

import com.memora.memora_ai.model.Decision;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DecisionRepository extends JpaRepository<Decision, Long> {

    List<Decision> findByUserIdAndCategory(String userId, String category);
}
