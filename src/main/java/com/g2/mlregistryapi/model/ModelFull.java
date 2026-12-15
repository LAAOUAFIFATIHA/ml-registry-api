package com.g2.mlregistryapi.dto;

import com.g2.mlregistryapi.model.MlModel;
import java.time.LocalDateTime;
import java.util.List;

public record ModelFull(String id, String name, String description, String framework,
                        String version, String artifactUrl, int downloads, List<String> tags,
                        LocalDateTime publishDate, UserPreview owner) {

    public static ModelFull from(MlModel m) {
        return new ModelFull(m.getId(), m.getName(), m.getDescription(), m.getFramework(),
                m.getVersion(), m.getArtifactUrl(), m.getDownloads(), List.copyOf(m.getTags()),
                m.getPublishDate(), UserPreview.from(m.getOwner()));
    }
}