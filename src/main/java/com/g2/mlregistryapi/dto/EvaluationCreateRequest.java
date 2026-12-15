package com.g2.mlregistryapi.dto;

import jakarta.validation.constraints.*;

public record EvaluationCreateRequest(
        @NotBlank @Pattern(regexp = "^(accuracy|f1|auc|rmse|mae)$") String metric,
        @NotNull Double value,
        @Size(min = 2, max = 100) String datasetName,
        @Size(min = 2, max = 500) String comment,
        @NotBlank String author,
        @NotBlank String model
) {
    @AssertTrue(message = "value invalide pour cette métrique")
    public boolean isValueValid() {
        if (metric == null || value == null) return true;   // déjà géré par @NotBlank / @NotNull
        return switch (metric) {
            case "accuracy", "f1", "auc" -> value >= 0 && value <= 1;
            case "rmse", "mae" -> value >= 0;
            default -> true;                                 // déjà géré par @Pattern
        };
    }
}