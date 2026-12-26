package com.g2.mlregistryapi.v2;

import com.g2.mlregistryapi.model.Evaluation;
import com.g2.mlregistryapi.model.MlModel;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

/** Briques de filtrage et de recherche ; un critère absent (null) est ignoré. */
public final class Filters {
    private Filters() {}

    private static <T> Specification<T> all() {
        return (root, query, cb) -> cb.conjunction();
    }

    /** Recherche sans distinction de casse dans au moins un des champs. */
    public static <T> Specification<T> search(String text, Collection<String> fields) {
        if (text == null || text.isBlank()) return all();
        String safe = text.trim().toLowerCase().replace("!", "!!").replace("%", "!%").replace("_", "!_");
        return (root, query, cb) -> cb.or(fields.stream()
                .map(f -> cb.like(cb.lower(root.<String>get(f)), "%" + safe + "%", '!'))
                .toArray(jakarta.persistence.criteria.Predicate[]::new));
    }

    public static <T> Specification<T> in(String field, List<String> values) {
        return values == null || values.isEmpty() ? all() : (root, query, cb) -> root.get(field).in(values);
    }

    public static <T> Specification<T> ref(String field, Object id) {
        return id == null ? all() : (root, query, cb) -> cb.equal(root.get(field).get("id"), id.toString());
    }

    public static <T, N extends Comparable<N>> Specification<T> between(String field, N min, N max) {
        return (root, query, cb) -> cb.and(
                min == null ? cb.conjunction() : cb.greaterThanOrEqualTo(root.<N>get(field), min),
                max == null ? cb.conjunction() : cb.lessThanOrEqualTo(root.<N>get(field), max));
    }

    public static <T> Specification<T> publishedBetween(LocalDate after, LocalDate before) {
        return between("publishDate", after == null ? null : after.atStartOfDay(),
                before == null ? null : before.atTime(23, 59, 59, 999_999_999));
    }

    public static Specification<MlModel> tag(String tag) {
        return tag == null ? all() : (root, query, cb) ->
                cb.isMember(tag.trim().toLowerCase(), root.<List<String>>get("tags"));
    }

    /** Modèles ayant au moins une évaluation avec cette métrique et une valeur dans l'intervalle. */
    public static Specification<MlModel> metric(String metric, Double min, Double max) {
        if (metric == null) return all();
        return (root, query, cb) -> {
            var sub = query.subquery(String.class);
            var evaluation = sub.from(Evaluation.class);
            sub.select(evaluation.get("id")).where(
                    cb.equal(evaluation.get("model"), root),
                    cb.equal(evaluation.get("metric"), metric),
                    min == null ? cb.conjunction() : cb.ge(evaluation.<Double>get("value"), min),
                    max == null ? cb.conjunction() : cb.le(evaluation.<Double>get("value"), max));
            return cb.exists(sub);
        };
    }
}
