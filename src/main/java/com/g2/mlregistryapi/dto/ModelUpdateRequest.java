package com.g2.mlregistryapi.dto;

import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.URL;
import java.util.List;

public record ModelUpdateRequest(
        @Size(min = 3, max = 50) String name,
        @Size(min = 6, max = 1000) String description,
        @Pattern(regexp = "^(pytorch|tensorflow|sklearn|xgboost|other)$") String framework,
        @Pattern(regexp = "^\\d+\\.\\d+\\.\\d+$") String version,
        @URL @Size(min = 6, max = 200) String artifactUrl,
        @PositiveOrZero Integer downloads,
        List<String> tags,
        String owner
) {}