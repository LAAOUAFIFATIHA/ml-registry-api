package com.g2.mlregistryapi.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.GZIPOutputStream;

/** Compresse les réponses GET avec gzip ou deflate, selon les coefficients q de Accept-Encoding. */
@Component
@Order(1)
public class CompressionFilter extends OncePerRequestFilter {
    private static final List<String> ALGORITHMS = List.of("gzip", "deflate");   // ordre du serveur si q égaux
    private static final int MIN_SIZE = 512;   // en dessous, compresser ne sert à rien

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        return !"GET".equals(request.getMethod()) || request.getRequestURI().startsWith("/h2-console");
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        ContentCachingResponseWrapper wrapper = new ContentCachingResponseWrapper(response);
        chain.doFilter(request, wrapper);

        response.addHeader(HttpHeaders.VARY, HttpHeaders.ACCEPT_ENCODING);
        String algorithm = choose(request.getHeader(HttpHeaders.ACCEPT_ENCODING));
        if (algorithm == null || wrapper.getStatus() != 200 || wrapper.getContentSize() < MIN_SIZE
                || !isText(wrapper.getContentType())) {
            wrapper.copyBodyToResponse();
            return;
        }
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (OutputStream out = algorithm.equals("gzip")
                ? new GZIPOutputStream(buffer) : new DeflaterOutputStream(buffer)) {
            out.write(wrapper.getContentAsByteArray());
        }
        response.setHeader(HttpHeaders.CONTENT_ENCODING, algorithm);
        response.setContentLength(buffer.size());
        buffer.writeTo(response.getOutputStream());
    }

    /** Renvoie l'algorithme préféré du client, ou null s'il ne veut pas de compression. */
    static String choose(String header) {
        if (header == null) return null;
        Map<String, Double> weights = new HashMap<>();
        for (String part : header.toLowerCase().split(",")) {
            String[] tokens = part.trim().split("\\s*;\\s*q\\s*=\\s*");
            double q = 1;
            if (tokens.length > 1) {
                try {
                    q = Double.parseDouble(tokens[1].trim());
                } catch (NumberFormatException e) {
                    q = 0;   // coefficient illisible : on ignore cet algorithme
                }
            }
            weights.put(tokens[0], q);
        }
        double any = weights.getOrDefault("*", 0.0);
        double best = weights.getOrDefault("identity", 0.0);   // le client peut préférer "sans compression"
        String chosen = null;
        for (String algorithm : ALGORITHMS) {
            double q = weights.getOrDefault(algorithm, any);
            if (q > 0 && (q > best || chosen == null && q == best)) {
                best = q;
                chosen = algorithm;
            }
        }
        return chosen;
    }

    private boolean isText(String type) {
        return type != null && type.matches("(text/|application/(json|xml|javascript)).*");
    }
}
