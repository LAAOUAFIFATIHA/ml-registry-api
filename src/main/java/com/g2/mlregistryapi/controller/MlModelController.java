package com.g2.mlregistryapi.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.g2.mlregistryapi.dto.*;
import com.g2.mlregistryapi.service.MlModelService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.UUID;

@RestController
@Tag(name = "Modeles")
public class MlModelController {

    private final MlModelService modelService;

    public MlModelController(MlModelService modelService) {
        this.modelService = modelService;
    }

    @Operation(summary = "Lister les modèles")
    @GetMapping("/models")
    public ListResponse<ModelPreview> list(@RequestParam(defaultValue = "0") @Min(0) int page,
                                           @RequestParam(defaultValue = "20") @Min(1) @Max(100) int limit) {
        return modelService.list(page, limit);
    }

    @Operation(summary = "Modèles d'un utilisateur")
    @GetMapping("/users/{id}/models")
    public ListResponse<ModelPreview> listByUser(@PathVariable UUID id,
                                                 @RequestParam(defaultValue = "0") @Min(0) int page,
                                                 @RequestParam(defaultValue = "20") @Min(1) @Max(100) int limit) {
        return modelService.listByUser(id.toString(), page, limit);
    }

    @Operation(summary = "Modèles par tag")
    @GetMapping("/tags/{tag}/models")
    public ListResponse<ModelPreview> listByTag(@PathVariable String tag,
                                                @RequestParam(defaultValue = "0") @Min(0) int page,
                                                @RequestParam(defaultValue = "20") @Min(1) @Max(100) int limit) {
        return modelService.listByTag(tag, page, limit);
    }

    @Operation(summary = "Consulter un modèle")
    @GetMapping("/models/{id}")
    public ModelFull getById(@PathVariable UUID id) {
        return modelService.getById(id.toString());
    }

    @Operation(summary = "Ajouter un modèle")
    @PostMapping("/models")
    public ResponseEntity<ModelFull> create(@Valid @RequestBody ModelCreateRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(modelService.create(req));
    }

    @Operation(summary = "Modifier un modèle")
    @PatchMapping("/models/{id}")
    public ModelFull update(@PathVariable UUID id, @Valid @RequestBody ModelUpdateRequest req) {
        return modelService.update(id.toString(), req);
    }

    @Operation(summary = "Supprimer un modèle")
    @DeleteMapping("/models/{id}")
    public Map<String, String> delete(@PathVariable UUID id) {
        return Map.of("id", modelService.delete(id.toString()));
    }
}