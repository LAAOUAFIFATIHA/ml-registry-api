package com.g2.mlregistryapi.v2;

import com.fasterxml.jackson.annotation.JsonProperty;
import tools.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import tools.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import tools.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

import java.util.List;
import java.util.Map;

@JacksonXmlRootElement(localName = "page")
public record PageV2<T>(@JacksonXmlElementWrapper(localName = "data") @JacksonXmlProperty(localName = "item")
                        List<T> data,
                        long total, long offset, int limit,
                        @JsonProperty("_links") Map<String, Link> links) implements Representation {}
