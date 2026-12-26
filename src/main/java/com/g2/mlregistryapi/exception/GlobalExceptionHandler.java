package com.g2.mlregistryapi.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpMediaTypeNotAcceptableException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    private final MessageSource messages;

    public GlobalExceptionHandler(MessageSource messages) {
        this.messages = messages;
    }

    // Construit la réponse {"error": "CODE", "message": "texte traduit"} avec le bon code HTTP
    private ResponseEntity<Map<String, String>> error(HttpStatus status, String code) {
        String message = messages.getMessage("error." + code, null, code, LocaleContextHolder.getLocale());
        // Toujours en JSON, même si le client avait demandé du CSV
        return ResponseEntity.status(status).contentType(MediaType.APPLICATION_JSON)
                .body(Map.of("error", code, "message", message));
    }

    // ---------- Nos erreurs métier (RESOURCE_NOT_FOUND, BODY_NOT_VALID lancées par les services) ----------
    @ExceptionHandler(ApiException.class)
    public ResponseEntity<Map<String, String>> handleApi(ApiException e) {
        return error(e.getStatus(), e.getError());
    }

    // ---------- BODY_NOT_VALID (400) : le corps de la requête est invalide ----------
    @ExceptionHandler({
            MethodArgumentNotValidException.class,     // règles @NotBlank, @Size, @Email... non respectées
            HttpMessageNotReadableException.class,     // JSON mal écrit, ou mauvais type ("value": "abc")
            HttpMediaTypeNotSupportedException.class   // le corps n'est pas envoyé en JSON
    })
    public ResponseEntity<Map<String, String>> handleBody(Exception e) {
        return error(HttpStatus.BAD_REQUEST, "BODY_NOT_VALID");
    }

    // ---------- PARAMS_NOT_VALID (400) : un paramètre d'URL a un mauvais format ----------
    @ExceptionHandler({
            MethodArgumentTypeMismatchException.class,     // /users/abc (pas un UUID), ?limit=abc
            HandlerMethodValidationException.class,        // ?page=-1, ?limit=500 (@Min / @Max)
            MissingServletRequestParameterException.class  // paramètre obligatoire manquant
    })
    public ResponseEntity<Map<String, String>> handleParams(Exception e) {
        return error(HttpStatus.BAD_REQUEST, "PARAMS_NOT_VALID");
    }

    // ---------- PATH_NOT_FOUND (404) : la route n'existe pas ----------
    @ExceptionHandler({NoResourceFoundException.class, NoHandlerFoundException.class})
    public ResponseEntity<Map<String, String>> handlePath(Exception e) {
        return error(HttpStatus.NOT_FOUND, "PATH_NOT_FOUND");
    }

    // ---------- 405 : la route existe mais pas avec ce verbe (ex. PUT /users) ----------
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<Map<String, String>> handleMethod(Exception e) {
        return error(HttpStatus.METHOD_NOT_ALLOWED, "METHOD_NOT_ALLOWED");
    }

    // ---------- NOT_ACCEPTABLE (406) : aucun format de Accept n'est disponible ----------
    @ExceptionHandler(HttpMediaTypeNotAcceptableException.class)
    public ResponseEntity<Map<String, String>> handleFormat(Exception e) {
        return error(HttpStatus.NOT_ACCEPTABLE, "NOT_ACCEPTABLE");
    }

    // ---------- SERVER_ERROR (500) : toute autre erreur imprévue ----------
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleServer(Exception e) {
        log.error("Erreur serveur inattendue", e);   // on garde la trace dans la console
        return error(HttpStatus.INTERNAL_SERVER_ERROR, "SERVER_ERROR");
    }
}