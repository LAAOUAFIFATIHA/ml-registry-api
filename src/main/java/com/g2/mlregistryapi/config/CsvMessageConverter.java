package com.g2.mlregistryapi.config;

import com.g2.mlregistryapi.v2.Representation;
import org.springframework.http.HttpInputMessage;
import org.springframework.http.HttpOutputMessage;
import org.springframework.http.MediaType;
import org.springframework.http.converter.AbstractHttpMessageConverter;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/** Écrit les représentations de la v2 en CSV : une ligne par ressource, sans les liens. */
@Component
public class CsvMessageConverter extends AbstractHttpMessageConverter<Representation> {
    private final JsonMapper mapper;

    public CsvMessageConverter(JsonMapper mapper) {
        super(StandardCharsets.UTF_8, new MediaType("text", "csv"));
        this.mapper = mapper;
    }

    @Override
    protected boolean supports(Class<?> type) {
        return Representation.class.isAssignableFrom(type);
    }

    @Override
    public boolean canRead(Class<?> type, MediaType mediaType) {
        return false;
    }

    @Override
    protected Representation readInternal(Class<? extends Representation> type, HttpInputMessage input) {
        throw new HttpMessageNotReadableException("CSV non accepté en entrée", input);
    }

    @Override
    protected void writeInternal(Representation value, HttpOutputMessage output) throws IOException {
        output.getBody().write(toCsv(mapper.valueToTree(value)).getBytes(StandardCharsets.UTF_8));
    }

    private String toCsv(JsonNode root) {
        List<Map<String, String>> rows = new ArrayList<>();
        for (JsonNode item : root.has("data") ? root.get("data") : List.of(root)) {
            Map<String, String> row = new LinkedHashMap<>();
            flatten("", item, row);
            rows.add(row);
        }
        Set<String> columns = new LinkedHashSet<>();
        rows.forEach(row -> columns.addAll(row.keySet()));

        StringBuilder csv = new StringBuilder(String.join(",", columns)).append("\r\n");
        for (Map<String, String> row : rows) {
            csv.append(columns.stream().map(c -> escape(row.getOrDefault(c, "")))
                    .collect(Collectors.joining(","))).append("\r\n");
        }
        return csv.toString();
    }

    // owner: {firstName: ...} devient la colonne owner.firstName ; une liste devient "a|b"
    private void flatten(String prefix, JsonNode node, Map<String, String> row) {
        node.properties().forEach(field -> {
            JsonNode value = field.getValue();
            String name = prefix + field.getKey();
            if (field.getKey().equals("_links")) return;
            if (value.isObject()) {
                flatten(name + ".", value, row);
            } else if (value.isArray()) {
                List<String> parts = new ArrayList<>();
                value.forEach(v -> parts.add(v.asString()));
                row.put(name, String.join("|", parts));
            } else {
                row.put(name, value.isNull() ? "" : value.asString());
            }
        });
    }

    private String escape(String s) {
        return s.matches("(?s).*[\",\r\n].*") ? '"' + s.replace("\"", "\"\"") + '"' : s;
    }
}
