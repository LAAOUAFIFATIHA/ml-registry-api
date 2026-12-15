package com.g2.mlregistryapi.dto;

import com.g2.mlregistryapi.model.Evaluation;
import java.time.LocalDateTime;

public record EvaluationResponse(String id, String metric, double value, String datasetName,
                                 String comment, UserPreview author, String model,
                                 LocalDateTime publishDate) {

    public static EvaluationResponse from(Evaluation e) {
        return new EvaluationResponse(e.getId(), e.getMetric(), e.getValue(), e.getDatasetName(),
                e.getComment(), UserPreview.from(e.getAuthor()), e.getModel().getId(),
                e.getPublishDate());
    }
}