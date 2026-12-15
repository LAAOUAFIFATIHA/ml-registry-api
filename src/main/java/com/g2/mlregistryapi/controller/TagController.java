package com.g2.mlregistryapi.controller;

import com.g2.mlregistryapi.dto.ListResponse;
import com.g2.mlregistryapi.service.TagService;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.web.bind.annotation.*;

@RestController
public class TagController {

    private final TagService tagService;

    public TagController(TagService tagService) {
        this.tagService = tagService;
    }

    @GetMapping("/tags")
    public ListResponse<String> list(@RequestParam(defaultValue = "0") @Min(0) int page,
                                     @RequestParam(defaultValue = "20") @Min(1) @Max(100) int limit) {
        return tagService.list(page, limit);
    }
}