package com.g2.mlregistryapi.controller;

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
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ListResponse<UserPreview> list(@RequestParam(defaultValue = "0") @Min(0) int page,
                                          @RequestParam(defaultValue = "20") @Min(1) @Max(100) int limit) {
        return userService.list(page, limit);
    }

    @GetMapping("/{id}")
    public UserFull getById(@PathVariable UUID id) {
        return userService.getById(id.toString());
    }

    @PostMapping
    public ResponseEntity<UserFull> create(@Valid @RequestBody UserCreateRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.create(req));
    }

    @PatchMapping("/{id}")
    public UserFull update(@PathVariable UUID id, @Valid @RequestBody UserUpdateRequest req) {
        return userService.update(id.toString(), req);
    }

    @DeleteMapping("/{id}")
    public Map<String, String> delete(@PathVariable UUID id) {
        return Map.of("id", userService.delete(id.toString()));
    }
}