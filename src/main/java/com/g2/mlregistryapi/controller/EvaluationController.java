package com.g2.mlregistryapi.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.g2.mlregistryapi.dto.*;
import com.g2.mlregistryapi.service.EvaluationService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.UUID;

@RestController
@Tag(name = "Evaluations")
public class EvaluationController {

    private final EvaluationService evaluationService;

    public EvaluationController(EvaluationService evaluationService) {
        this.evaluationService = evaluationService;
    }

    @Operation(summary = "Lister les évaluations")
    @GetMapping("/evaluations")
    public ListResponse<EvaluationResponse> list(@RequestParam(defaultValue = "0") @Min(0) int page,
                                                 @RequestParam(defaultValue = "20") @Min(1) @Max(100) int limit) {
        return evaluationService.list(page, limit);
    }

    @Operation(summary = "Évaluations d'un modèle")
    @GetMapping("/models/{id}/evaluations")
    public ListResponse<EvaluationResponse> listByModel(@PathVariable UUID id,
                                                        @RequestParam(defaultValue = "0") @Min(0) int page,
                                                        @RequestParam(defaultValue = "20") @Min(1) @Max(100) int limit) {
        return evaluationService.listByModel(id.toString(), page, limit);
    }

    @Operation(summary = "Évaluations d'un utilisateur")
    @GetMapping("/users/{id}/evaluations")
    public ListResponse<EvaluationResponse> listByUser(@PathVariable UUID id,
                                                       @RequestParam(defaultValue = "0") @Min(0) int page,
                                                       @RequestParam(defaultValue = "20") @Min(1) @Max(100) int limit) {
        return evaluationService.listByUser(id.toString(), page, limit);
    }

    @Operation(summary = "Ajouter une évaluation")
    @PostMapping("/evaluations")
    public ResponseEntity<EvaluationResponse> create(@Valid @RequestBody EvaluationCreateRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(evaluationService.create(req));
    }

    @Operation(summary = "Supprimer une évaluation")
    @DeleteMapping("/evaluations/{id}")
    public Map<String, String> delete(@PathVariable UUID id) {
        return Map.of("id", evaluationService.delete(id.toString()));
    }
}