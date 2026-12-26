package com.g2.mlregistryapi.v2;

import com.g2.mlregistryapi.dto.UserCreateRequest;
import com.g2.mlregistryapi.dto.UserUpdateRequest;
import com.g2.mlregistryapi.model.User;
import com.g2.mlregistryapi.repository.UserRepository;
import com.g2.mlregistryapi.service.UserService;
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
import java.util.List;
import java.util.Set;
import java.util.UUID;

@RestController
@RequestMapping(path = "/v2/users", produces = {"application/json", "application/xml", "text/csv"})
@Tag(name = "Utilisateurs", description = "Propriétaires de modèles et auteurs d'évaluations")
public class UserV2Controller {
    private final UserRepository repository;
    private final UserService service;
    private final Assembler assembler;

    public UserV2Controller(UserRepository repository, UserService service, Assembler assembler) {
        this.repository = repository;
        this.service = service;
        this.assembler = assembler;
    }

    @GetMapping
    @Operation(operationId = "listUsers", summary = "Lister et rechercher des utilisateurs")
    public ResponseEntity<PageV2<UserV2>> list(
            @Parameter(description = "Numéro de page, à partir de 0") @RequestParam(required = false) @Min(0) Integer page,
            @Parameter(description = "Position du premier élément (à la place de page)") @RequestParam(required = false) @Min(0) Integer offset,
            @Parameter(description = "Nombre d'éléments") @RequestParam(defaultValue = "20") @Min(1) @Max(100) int limit,
            @Parameter(description = "Tri : firstName, lastName, organization, registerDate", example = "lastName")
            @RequestParam(defaultValue = "-registerDate") String sort,
            @Parameter(description = "Recherche dans le prénom, le nom et l'organisation") @RequestParam(required = false) String q) {
        var pageable = Paging.of(page, offset, limit, sort,
                Set.of("firstName", "lastName", "organization", "registerDate"));
        var filter = Filters.<User>search(q, List.of("firstName", "lastName", "organization"));
        return assembler.page(repository.findAll(filter, pageable), assembler::userPreview, "/v2/users");
    }

    @GetMapping("/{id}")
    @Operation(operationId = "getUser", summary = "Consulter un utilisateur")
    public ResponseEntity<UserV2> get(@PathVariable UUID id) {
        User u = find(id);
        return assembler.cached(assembler.user(u), u.getRegisterDate(), u.getUpdateDate());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(operationId = "createUser", summary = "Ajouter un utilisateur")
    public ResponseEntity<UserV2> create(@Valid @RequestBody UserCreateRequest req) {
        UserV2 u = assembler.user(find(UUID.fromString(service.create(req).id())));
        return ResponseEntity.created(URI.create(u.links().get("self").href())).body(u);
    }

    @PatchMapping("/{id}")
    @Operation(operationId = "updateUser", summary = "Modifier un utilisateur (sauf son e-mail)")
    public UserV2 update(@PathVariable UUID id, @Valid @RequestBody UserUpdateRequest req) {
        service.update(id.toString(), req);
        return assembler.user(find(id));
    }

    @DeleteMapping(path = "/{id}", produces = {})
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(operationId = "deleteUser", summary = "Supprimer un utilisateur, ses modèles et ses évaluations")
    public void delete(@PathVariable UUID id) {
        service.delete(id.toString());
    }

    private User find(UUID id) {
        return repository.findById(id.toString())
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "RESOURCE_NOT_FOUND"));
    }
}
