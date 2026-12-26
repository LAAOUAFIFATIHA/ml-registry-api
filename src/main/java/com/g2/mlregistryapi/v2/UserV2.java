package com.g2.mlregistryapi.v2;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonRootName;
import com.g2.mlregistryapi.model.Location;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;

@JsonRootName("user")
@JsonInclude(JsonInclude.Include.NON_NULL)
public record UserV2(String id, String title, String firstName, String lastName, String organization, String picture,
                     @Schema(description = "Données personnelles : absentes des listes") String email,
                     String phone, LocalDate dateOfBirth, Location location,
                     LocalDateTime registerDate,
                     @Schema(description = "Date au format de la langue choisie", example = "26/12/2026 14:30")
                     String registerDateText,
                     @JsonProperty("_links") Map<String, Link> links) implements Representation {}
