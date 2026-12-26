package com.g2.mlregistryapi.v2;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonRootName;

import java.util.Map;

@JsonRootName("tag")
public record TagV2(String name, @JsonProperty("_links") Map<String, Link> links) implements Representation {}
