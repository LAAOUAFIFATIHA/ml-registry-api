package com.g2.mlregistryapi.v2;

/** Lien HATEOAS : où aller, avec quelle méthode, et pour quoi faire (texte traduit). */
public record Link(String href, String method, String title) {}
