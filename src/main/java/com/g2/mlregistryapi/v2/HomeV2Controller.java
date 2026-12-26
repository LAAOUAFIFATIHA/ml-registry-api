package com.g2.mlregistryapi.v2;

import com.g2.mlregistryapi.repository.MlModelRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriUtils;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Point d'entrée de la v2 (d'où un client découvre tout le reste) et tags. */
@RestController
public class HomeV2Controller {
    private final Assembler assembler;
    private final MlModelRepository repository;

    public HomeV2Controller(Assembler assembler, MlModelRepository repository) {
        this.assembler = assembler;
        this.repository = repository;
    }

    @GetMapping(path = "/v2", produces = {"application/json", "application/xml", "text/csv"})
    @Tag(name = "Accueil", description = "Point d'entrée de l'API")
    @Operation(operationId = "getHome", summary = "Point d'entrée : liens vers toutes les ressources")
    public HomeV2 home() {
        Map<String, Link> links = new LinkedHashMap<>();
        links.put("self", assembler.link("self", "GET", "/v2"));
        for (String rel : List.of("models", "users", "evaluations", "tags")) {
            links.put(rel, assembler.link(rel, "GET", "/v2/" + rel));
        }
        links.put("docs", assembler.link("docs", "GET", "/swagger-ui.html"));
        return new HomeV2(assembler.text("accueil"), LocaleContextHolder.getLocale().getLanguage(),
                assembler.date(LocalDateTime.now()), links);
    }

    @GetMapping(path = "/v2/tags", produces = {"application/json", "application/xml", "text/csv"})
    @Tag(name = "Tags", description = "Mots-clés des modèles")
    @Operation(operationId = "listTags", summary = "Lister et rechercher les tags")
    public ResponseEntity<PageV2<TagV2>> tags(
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "20") @Min(1) @Max(100) int limit,
            @Parameter(description = "Tri par nom : name ou -name") @RequestParam(defaultValue = "name") @Pattern(regexp = "-?name") String sort,
            @Parameter(description = "Texte recherché") @RequestParam(defaultValue = "") String q) {
        List<String> found = repository.findAllTags().stream()
                .filter(t -> t.contains(q.trim().toLowerCase())).toList();
        if (sort.startsWith("-")) found = found.reversed();
        List<String> content = found.stream().skip((long) page * limit).limit(limit).toList();
        return assembler.page(new PageImpl<>(content, PageRequest.of(page, limit), found.size()), this::tag, null);
    }

    private TagV2 tag(String name) {
        String query = "?tag=" + UriUtils.encode(name, StandardCharsets.UTF_8);
        return new TagV2(name, Map.of("models", assembler.link("models", "GET", "/v2/models" + query)));
    }
}
