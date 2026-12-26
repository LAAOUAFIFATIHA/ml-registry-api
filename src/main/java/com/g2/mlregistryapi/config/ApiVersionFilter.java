package com.g2.mlregistryapi.config;

import com.g2.mlregistryapi.exception.ApiException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;
import org.springframework.web.servlet.LocaleResolver;

import java.io.IOException;

/**
 * Deux techniques pour choisir la version :
 * 1. dans l'URL : /v1/models ou /v2/models ;
 * 2. avec l'en-tête X-API-Version sur /models (version 1 par défaut).
 */
@Component
@Order(2)
public class ApiVersionFilter extends OncePerRequestFilter {
    public static final String HEADER = "X-API-Version";

    private final HandlerExceptionResolver exceptionResolver;
    private final LocaleResolver localeResolver;

    public ApiVersionFilter(@Qualifier("handlerExceptionResolver") HandlerExceptionResolver exceptionResolver,
                            LocaleResolver localeResolver) {
        this.exceptionResolver = exceptionResolver;
        this.localeResolver = localeResolver;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        String path = request.getRequestURI();
        String target = path;
        String version = null;

        if (path.equals("/v1") || path.startsWith("/v1/")) {
            version = "1";
            target = path.length() > 3 ? path.substring(3) : "/";
        } else if (path.equals("/v2") || path.startsWith("/v2/")) {
            version = "2";
        } else if (path.matches("/|/(models|users|evaluations|tags)(/.*)?")) {
            version = request.getHeader(HEADER) == null ? "1" : request.getHeader(HEADER).trim();
            if (version.equals("2")) {
                target = path.equals("/") ? "/v2" : "/v2" + path;
            } else if (!version.equals("1")) {
                LocaleContextHolder.setLocale(localeResolver.resolveLocale(request));
                exceptionResolver.resolveException(request, response, null,
                        new ApiException(HttpStatus.BAD_REQUEST, "VERSION_NOT_VALID"));
                return;
            }
        }
        if (version != null) {
            response.setHeader(HEADER, version);
        }
        chain.doFilter(target.equals(path) ? request : new RewrittenRequest(request, target), response);
    }

    private static class RewrittenRequest extends HttpServletRequestWrapper {
        private final String path;

        RewrittenRequest(HttpServletRequest request, String path) {
            super(request);
            this.path = path;
        }

        @Override public String getRequestURI() { return path; }
        @Override public String getServletPath() { return path; }

        @Override
        public StringBuffer getRequestURL() {
            String url = super.getRequestURL().toString();
            return new StringBuffer(url.substring(0, url.length() - super.getRequestURI().length()) + path);
        }
    }
}
