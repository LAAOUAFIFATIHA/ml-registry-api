package com.g2.mlregistryapi.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.g2.mlregistryapi.dto.*;
import com.g2.mlregistryapi.service.UserService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.UUID;

@RestController
@Tag(name = "Utilisateurs")
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @Operation(summary = "Lister les utilisateurs")
    @GetMapping
    public ListResponse<UserPreview> list(@RequestParam(defaultValue = "0") @Min(0) int page,
                                          @RequestParam(defaultValue = "20") @Min(1) @Max(100) int limit) {
        return userService.list(page, limit);
    }

    @Operation(summary = "Consulter un utilisateur")
    @GetMapping("/{id}")
    public UserFull getById(@PathVariable UUID id) {
        return userService.getById(id.toString());
    }

    @Operation(summary = "Ajouter un utilisateur")
    @PostMapping
    public ResponseEntity<UserFull> create(@Valid @RequestBody UserCreateRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.create(req));
    }

    @Operation(summary = "Modifier un utilisateur")
    @PatchMapping("/{id}")
    public UserFull update(@PathVariable UUID id, @Valid @RequestBody UserUpdateRequest req) {
        return userService.update(id.toString(), req);
    }

    @Operation(summary = "Supprimer un utilisateur")
    @DeleteMapping("/{id}")
    public Map<String, String> delete(@PathVariable UUID id) {
        return Map.of("id", userService.delete(id.toString()));
    }
}