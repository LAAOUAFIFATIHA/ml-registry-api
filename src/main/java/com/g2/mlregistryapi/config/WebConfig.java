package com.g2.mlregistryapi.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.filter.ShallowEtagHeaderFilter;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.config.annotation.ContentNegotiationConfigurer;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.i18n.AcceptHeaderLocaleResolver;

import java.util.List;
import java.util.Locale;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    private final String[] allowedOrigins;

    public WebConfig(@Value("${app.cors.allowed-origins}") String[] allowedOrigins) {
        this.allowedOrigins = allowedOrigins;
    }

    // ---------- CORS : seuls ces clients web peuvent appeler l'API ----------
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins(allowedOrigins)
                .allowedMethods("GET", "POST", "PATCH", "DELETE")
                .allowedHeaders("Content-Type", "Accept", "Accept-Language", "X-API-Version", "If-None-Match")
                .exposedHeaders("ETag", "Location", "X-Total-Count", "X-API-Version", "Content-Language")
                .maxAge(3600);
    }

    // ---------- Format par défaut si le client n'envoie pas Accept ----------
    @Override
    public void configureContentNegotiation(ContentNegotiationConfigurer configurer) {
        configurer.defaultContentType(MediaType.APPLICATION_JSON);
    }

    // ---------- Langue : ?lang=en, sinon Accept-Language, sinon français ----------
    @Bean
    public LocaleResolver localeResolver() {
        List<Locale> supported = List.of(Locale.FRENCH, Locale.ENGLISH);
        AcceptHeaderLocaleResolver resolver = new AcceptHeaderLocaleResolver() {
            @Override
            public Locale resolveLocale(HttpServletRequest request) {
                String lang = request.getParameter("lang");
                return supported.stream().filter(l -> l.getLanguage().equalsIgnoreCase(lang)).findFirst()
                        .orElseGet(() -> super.resolveLocale(request));
            }
        };
        resolver.setSupportedLocales(supported);
        resolver.setDefaultLocale(Locale.FRENCH);
        return resolver;
    }

    // ---------- Cache : ETag calculé sur le contenu, 304 si If-None-Match correspond ----------
    @Bean
    public FilterRegistrationBean<ShallowEtagHeaderFilter> etagFilter() {
        ShallowEtagHeaderFilter filter = new ShallowEtagHeaderFilter();
        filter.setWriteWeakETag(true);   // faible : la même valeur sert avec ou sans compression
        FilterRegistrationBean<ShallowEtagHeaderFilter> bean = new FilterRegistrationBean<>(filter);
        bean.setOrder(3);
        return bean;
    }

    // ---------- Vary : la réponse dépend de ces en-têtes, le cache doit les distinguer ----------
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new HandlerInterceptor() {
            @Override
            public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
                response.setHeader(HttpHeaders.CONTENT_LANGUAGE, LocaleContextHolder.getLocale().getLanguage());
                response.addHeader(HttpHeaders.VARY, "Accept, Accept-Language, X-API-Version");
                return true;
            }
        }).excludePathPatterns("/swagger-ui/**", "/v3/api-docs/**");
    }
}
