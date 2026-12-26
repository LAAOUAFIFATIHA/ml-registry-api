package com.g2.mlregistryapi.v2;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonRootName;

import java.util.Map;

@JsonRootName("home")
public record HomeV2(String message, String language, String date,
                     @JsonProperty("_links") Map<String, Link> links) implements Representation {}
