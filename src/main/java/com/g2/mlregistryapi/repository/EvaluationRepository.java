package com.g2.mlregistryapi.repository;

import com.g2.mlregistryapi.model.Evaluation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import java.util.List;

public interface EvaluationRepository extends JpaRepository<Evaluation, String>, JpaSpecificationExecutor<Evaluation> {

    // Avec pagination : pour les listes
    Page<Evaluation> findByModelId(String modelId, Pageable pageable);
    Page<Evaluation> findByAuthorId(String authorId, Pageable pageable);

    // Sans pagination : pour les suppressions en cascade
    List<Evaluation> findAllByModelId(String modelId);
    List<Evaluation> findAllByAuthorId(String authorId);
}