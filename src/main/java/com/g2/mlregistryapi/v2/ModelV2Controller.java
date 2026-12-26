package com.g2.mlregistryapi.v2;

import com.g2.mlregistryapi.dto.ModelCreateRequest;
import com.g2.mlregistryapi.dto.ModelUpdateRequest;
import com.g2.mlregistryapi.model.MlModel;
import com.g2.mlregistryapi.repository.MlModelRepository;
import com.g2.mlregistryapi.service.MlModelService;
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
@RequestMapping(path = "/v2/models", produces = {"application/json", "application/xml", "text/csv"})
@Tag(name = "Modeles", description = "Modèles de Machine Learning du registre")
public class ModelV2Controller {
    private static final String METRICS = "^(accuracy|f1|auc|rmse|mae)$";

    private final MlModelRepository repository;
    private final MlModelService service;
    private final Assembler assembler;

    public ModelV2Controller(MlModelRepository repository, MlModelService service, Assembler assembler) {
        this.repository = repository;
        this.service = service;
        this.assembler = assembler;
    }

    @GetMapping
    @Operation(operationId = "listModels", summary = "Lister, filtrer, trier et rechercher des modèles")
    public ResponseEntity<PageV2<ModelV2>> list(
            @Parameter(description = "Numéro de page, à partir de 0") @RequestParam(required = false) @Min(0) Integer page,
            @Parameter(description = "Position du premier élément (à la place de page)") @RequestParam(required = false) @Min(0) Integer offset,
            @Parameter(description = "Nombre d'éléments") @RequestParam(defaultValue = "20") @Min(1) @Max(100) int limit,
            @Parameter(description = "Tri : name, framework, version, downloads, publishDate ; - pour l'ordre décroissant", example = "-downloads,name")
            @RequestParam(defaultValue = "-publishDate") String sort,
            @Parameter(description = "Texte recherché") @RequestParam(required = false) String q,
            @Parameter(description = "Champs de la recherche : name, description") @RequestParam(defaultValue = "name,description") List<@Pattern(regexp = "name|description") String> searchIn,
            @Parameter(description = "Un ou plusieurs frameworks", example = "pytorch,sklearn") @RequestParam(required = false) List<@Pattern(regexp = "pytorch|tensorflow|sklearn|xgboost|other") String> framework,
            @Parameter(description = "Tag") @RequestParam(required = false) String tag,
            @Parameter(description = "Identifiant du propriétaire") @RequestParam(required = false) UUID owner,
            @RequestParam(required = false) @Min(0) Integer minDownloads,
            @RequestParam(required = false) @Min(0) Integer maxDownloads,
            @Parameter(description = "Modèles évalués avec cette métrique") @RequestParam(required = false) @Pattern(regexp = METRICS) String metric,
            @Parameter(description = "Valeur minimale de la métrique") @RequestParam(required = false) Double minValue,
            @Parameter(description = "Valeur maximale de la métrique") @RequestParam(required = false) Double maxValue,
            @Parameter(description = "Publié à partir de cette date") @RequestParam(required = false) LocalDate publishedAfter,
            @Parameter(description = "Publié jusqu'à cette date") @RequestParam(required = false) LocalDate publishedBefore) {
        if (metric == null && (minValue != null || maxValue != null)) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "PARAMS_NOT_VALID");   // valeur de quelle métrique ?
        }
        var pageable = Paging.of(page, offset, limit, sort,
                Set.of("name", "framework", "version", "downloads", "publishDate"));
        var filter = allOf(
                Filters.<MlModel>search(q, searchIn),
                Filters.in("framework", framework),
                Filters.tag(tag),
                Filters.ref("owner", owner),
                Filters.between("downloads", minDownloads, maxDownloads),
                Filters.metric(metric, minValue, maxValue),
                Filters.publishedBetween(publishedAfter, publishedBefore));
        return assembler.page(repository.findAll(filter, pageable), assembler::model, "/v2/models");
    }

    @GetMapping("/{id}")
    @Operation(operationId = "getModel", summary = "Consulter un modèle")
    public ResponseEntity<ModelV2> get(@PathVariable UUID id) {
        MlModel m = find(id);
        return assembler.cached(assembler.model(m), m.getPublishDate(), m.getUpdateDate(), m.getOwner().getUpdateDate());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(operationId = "createModel", summary = "Ajouter un modèle")
    public ResponseEntity<ModelV2> create(@Valid @RequestBody ModelCreateRequest req) {
        ModelV2 m = assembler.model(find(UUID.fromString(service.create(req).id())));
        return ResponseEntity.created(URI.create(m.links().get("self").href())).body(m);
    }

    @PatchMapping("/{id}")
    @Operation(operationId = "updateModel", summary = "Modifier un modèle")
    public ModelV2 update(@PathVariable UUID id, @Valid @RequestBody ModelUpdateRequest req) {
        service.update(id.toString(), req);
        return assembler.model(find(id));
    }

    @DeleteMapping(path = "/{id}", produces = {})
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(operationId = "deleteModel", summary = "Supprimer un modèle et ses évaluations")
    public void delete(@PathVariable UUID id) {
        service.delete(id.toString());
    }

    private MlModel find(UUID id) {
        return repository.findById(id.toString())
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "RESOURCE_NOT_FOUND"));
    }
}
