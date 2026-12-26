package com.g2.mlregistryapi.v2;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonRootName;
import com.g2.mlregistryapi.dto.UserPreview;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.Map;

@JsonRootName("evaluation")
public record EvaluationV2(String id, String metric, double value, String datasetName, String comment,
                           UserPreview author, String model, LocalDateTime publishDate,
                           @Schema(description = "Date au format de la langue choisie", example = "26/12/2026 14:30")
                           String publishDateText,
                           @JsonProperty("_links") Map<String, Link> links) implements Representation {}
