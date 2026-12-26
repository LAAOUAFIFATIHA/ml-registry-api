package com.g2.mlregistryapi.v2;

import com.g2.mlregistryapi.dto.UserPreview;
import com.g2.mlregistryapi.model.Evaluation;
import com.g2.mlregistryapi.model.MlModel;
import com.g2.mlregistryapi.model.User;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.data.domain.Page;
import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/** Construit les réponses de la v2 : liens HATEOAS, dates et textes traduits, en-têtes de cache. */
@Component
public class Assembler {
    private final MessageSource messages;

    public Assembler(MessageSource messages) {
        this.messages = messages;
    }

    // ---------- Traduction ----------
    public String text(String key) {
        return messages.getMessage(key, null, LocaleContextHolder.getLocale());
    }

    public String date(LocalDateTime date) {
        return date == null ? null
                : date.format(DateTimeFormatter.ofPattern(text("date.format"), LocaleContextHolder.getLocale()));
    }

    // ---------- Liens ----------
    public Link link(String rel, String method, String path) {
        String base = ServletUriComponentsBuilder.fromCurrentContextPath().toUriString();
        return new Link(base + path, method, text("link." + rel));
    }

    private Map<String, Link> itemLinks(String path, boolean updatable) {
        Map<String, Link> links = new LinkedHashMap<>();
        links.put("self", link("self", "GET", path));
        if (updatable) links.put("update", link("update", "PATCH", path));
        links.put("delete", link("delete", "DELETE", path));
        return links;
    }

    // ---------- Ressources ----------
    public ModelV2 model(MlModel m) {
        Map<String, Link> links = itemLinks("/v2/models/" + m.getId(), true);
        links.put("owner", link("owner", "GET", "/v2/users/" + m.getOwner().getId()));
        links.put("evaluations", link("evaluations", "GET", "/v2/evaluations?model=" + m.getId()));
        return new ModelV2(m.getId(), m.getName(), m.getDescription(), m.getFramework(), m.getVersion(),
                m.getArtifactUrl(), m.getDownloads(), List.copyOf(m.getTags()), m.getPublishDate(),
                date(m.getPublishDate()), UserPreview.from(m.getOwner()), links);
    }

    public UserV2 user(User u) {
        return user(u, true);
    }

    public UserV2 userPreview(User u) {
        return user(u, false);
    }

    private UserV2 user(User u, boolean full) {
        Map<String, Link> links = itemLinks("/v2/users/" + u.getId(), true);
        links.put("models", link("models", "GET", "/v2/models?owner=" + u.getId()));
        links.put("evaluations", link("evaluations", "GET", "/v2/evaluations?author=" + u.getId()));
        return new UserV2(u.getId(), u.getTitle(), u.getFirstName(), u.getLastName(), u.getOrganization(),
                u.getPicture(), full ? u.getEmail() : null, full ? u.getPhone() : null,
                full ? u.getDateOfBirth() : null, full ? u.getLocation() : null,
                u.getRegisterDate(), date(u.getRegisterDate()), links);
    }

    public EvaluationV2 evaluation(Evaluation e) {
        Map<String, Link> links = itemLinks("/v2/evaluations/" + e.getId(), false);
        links.put("model", link("model", "GET", "/v2/models/" + e.getModel().getId()));
        links.put("author", link("author", "GET", "/v2/users/" + e.getAuthor().getId()));
        return new EvaluationV2(e.getId(), e.getMetric(), e.getValue(), e.getDatasetName(), e.getComment(),
                UserPreview.from(e.getAuthor()), e.getModel().getId(), e.getPublishDate(),
                date(e.getPublishDate()), links);
    }

    // ---------- Listes : liens de navigation, total et durée de cache ----------
    public <E, T> ResponseEntity<PageV2<T>> page(Page<E> p, Function<E, T> mapper, String createPath) {
        long offset = p.getPageable().getOffset();
        int limit = p.getPageable().getPageSize();
        long total = p.getTotalElements();

        Map<String, Link> links = new LinkedHashMap<>();
        links.put("self", new Link(ServletUriComponentsBuilder.fromCurrentRequest().toUriString(), "GET", text("link.self")));
        links.put("first", pageLink("first", 0, limit));
        if (offset > 0) links.put("prev", pageLink("prev", Math.max(0, offset - limit), limit));
        if (offset + limit < total) links.put("next", pageLink("next", offset + limit, limit));
        links.put("last", pageLink("last", total == 0 ? 0 : (total - 1) / limit * limit, limit));
        if (createPath != null) links.put("create", link("create", "POST", createPath));

        return ResponseEntity.ok()
                .cacheControl(CacheControl.maxAge(Duration.ofSeconds(30)).mustRevalidate())
                .header("X-Total-Count", String.valueOf(total))
                .body(new PageV2<>(p.getContent().stream().map(mapper).toList(), total, offset, limit, links));
    }

    // Garde les filtres de la requête ; reste en mode page ou offset selon le choix du client
    private Link pageLink(String rel, long offset, int limit) {
        var uri = ServletUriComponentsBuilder.fromCurrentRequest();
        boolean byOffset = uri.build().getQueryParams().containsKey("offset");
        uri.replaceQueryParam(byOffset ? "offset" : "page", byOffset ? offset : offset / limit);
        return new Link(uri.replaceQueryParam("limit", limit).toUriString(), "GET", text("link." + rel));
    }

    // ---------- Une ressource : Cache-Control et Last-Modified (l'ETag est ajouté par le filtre) ----------
    public <T> ResponseEntity<T> cached(T body, LocalDateTime... dates) {
        LocalDateTime last = LocalDateTime.MIN;
        for (LocalDateTime d : dates) if (d != null && d.isAfter(last)) last = d;
        var response = ResponseEntity.ok().cacheControl(CacheControl.maxAge(Duration.ofSeconds(60)).mustRevalidate());
        if (last != LocalDateTime.MIN) response.lastModified(last.atZone(ZoneId.systemDefault()));
        return response.body(body);
    }
}
