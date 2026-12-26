package com.g2.mlregistryapi.v2;

import com.g2.mlregistryapi.dto.EvaluationCreateRequest;
import com.g2.mlregistryapi.model.Evaluation;
import com.g2.mlregistryapi.repository.EvaluationRepository;
import com.g2.mlregistryapi.service.EvaluationService;
import com.g2.mlregistryapi.exception.ApiException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import static org.springframework.data.jpa.domain.Specification.allOf;

@RestController
@RequestMapping(path = "/v2/evaluations", produces = {"application/json", "application/xml", "text/csv"})
@Tag(name = "Evaluations", description = "Résultats obtenus par les modèles")
public class EvaluationV2Controller {
    private final EvaluationRepository repository;
    private final EvaluationService service;
    private final Assembler assembler;

    public EvaluationV2Controller(EvaluationRepository repository, EvaluationService service, Assembler assembler) {
        this.repository = repository;
        this.service = service;
        this.assembler = assembler;
    }

    @GetMapping
    @Operation(operationId = "listEvaluations", summary = "Lister et filtrer des évaluations")
    public ResponseEntity<PageV2<EvaluationV2>> list(
            @Parameter(description = "Numéro de page, à partir de 0") @RequestParam(required = false) @Min(0) Integer page,
            @Parameter(description = "Position du premier élément (à la place de page)") @RequestParam(required = false) @Min(0) Integer offset,
            @Parameter(description = "Nombre d'éléments") @RequestParam(defaultValue = "20") @Min(1) @Max(100) int limit,
            @Parameter(description = "Tri : metric, value, datasetName, publishDate", example = "metric,-value")
            @RequestParam(defaultValue = "-publishDate") String sort,
            @Parameter(description = "Recherche dans le jeu de données et le commentaire") @RequestParam(required = false) String q,
            @Parameter(description = "Une ou plusieurs métriques") @RequestParam(required = false) List<@Pattern(regexp = "accuracy|f1|auc|rmse|mae") String> metric,
            @Parameter(description = "Identifiant du modèle") @RequestParam(required = false) UUID model,
            @Parameter(description = "Identifiant de l'auteur") @RequestParam(required = false) UUID author,
            @RequestParam(required = false) Double minValue,
            @RequestParam(required = false) Double maxValue,
            @RequestParam(required = false) LocalDate publishedAfter,
            @RequestParam(required = false) LocalDate publishedBefore) {
        var pageable = Paging.of(page, offset, limit, sort, Set.of("metric", "value", "datasetName", "publishDate"));
        var filter = allOf(
                Filters.<Evaluation>search(q, List.of("datasetName", "comment")),
                Filters.in("metric", metric),
                Filters.ref("model", model),
                Filters.ref("author", author),
                Filters.between("value", minValue, maxValue),
                Filters.publishedBetween(publishedAfter, publishedBefore));
        return assembler.page(repository.findAll(filter, pageable), assembler::evaluation, "/v2/evaluations");
    }

    @GetMapping("/{id}")
    @Operation(operationId = "getEvaluation", summary = "Consulter une évaluation")
    public ResponseEntity<EvaluationV2> get(@PathVariable UUID id) {
        Evaluation e = find(id);
        return assembler.cached(assembler.evaluation(e), e.getPublishDate(), e.getAuthor().getUpdateDate());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(operationId = "createEvaluation", summary = "Ajouter une évaluation")
    public ResponseEntity<EvaluationV2> create(@Valid @RequestBody EvaluationCreateRequest req) {
        EvaluationV2 e = assembler.evaluation(find(UUID.fromString(service.create(req).id())));
        return ResponseEntity.created(URI.create(e.links().get("self").href())).body(e);
    }

    @DeleteMapping(path = "/{id}", produces = {})
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(operationId = "deleteEvaluation", summary = "Supprimer une évaluation")
    public void delete(@PathVariable UUID id) {
        service.delete(id.toString());
    }

    private Evaluation find(UUID id) {
        return repository.findById(id.toString())
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "RESOURCE_NOT_FOUND"));
    }
}
