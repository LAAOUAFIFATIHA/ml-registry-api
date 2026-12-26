package com.g2.mlregistryapi.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
@Tag(name = "Accueil")
public class HelloController {

    @Operation(summary = "Message d'accueil")
    @GetMapping("/")
    public Map<String, String> accueil() {
        return Map.of("message", "Bienvenue sur mon API de registre de modèles ML, déployée automatiquement par CI/CD");
    }

    @Operation(summary = "Dire bonjour")
    @GetMapping("/hello/{nom}")
    public Map<String, String> direBonjour(@PathVariable String nom) {
        return Map.of("message", "Bonjour " + nom + " !");
    }

    // Route de démonstration : provoque volontairement une erreur serveur
    @Operation(summary = "Simuler une erreur serveur")
    @GetMapping("/debug/server-error")
    public Map<String, String> serverError() {
        throw new IllegalStateException("Erreur simulée pour tester SERVER_ERROR");
    }
}