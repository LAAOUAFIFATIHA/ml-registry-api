package com.g2.mlregistryapi.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

// Indique quel commit est réellement déployé
@RestController
@Tag(name = "Accueil")
public class VersionController {

    private final String commit;

    public VersionController(@Value("${app.commit}") String commit) {
        this.commit = commit;
    }

    @Operation(summary = "Commit déployé")
    @GetMapping("/version")
    public Map<String, String> version() {
        return Map.of("application", "ml-registry-api", "commit", commit);
    }
}
