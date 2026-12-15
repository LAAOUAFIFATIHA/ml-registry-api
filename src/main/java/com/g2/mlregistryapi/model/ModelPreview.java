package com.g2.mlregistryapi.dto;

import com.g2.mlregistryapi.model.MlModel;
import java.time.LocalDateTime;
import java.util.List;

public record ModelPreview(String id, String name, String description, String framework,
                           String version, int downloads, List<String> tags,
                           LocalDateTime publishDate, UserPreview owner) {

    public static ModelPreview from(MlModel m) {
        String d = m.getDescription();
        if (d != null && d.length() > 50) {
            d = d.substring(0, 47) + "...";
        }
        return new ModelPreview(m.getId(), m.getName(), d, m.getFramework(), m.getVersion(),
                m.getDownloads(), List.copyOf(m.getTags()), m.getPublishDate(),
                UserPreview.from(m.getOwner()));
    }
}