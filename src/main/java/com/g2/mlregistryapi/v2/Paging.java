package com.g2.mlregistryapi.v2;

import com.g2.mlregistryapi.exception.ApiException;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/** Pagination (page ou offset) et tri (ex. sort=-downloads,name). */
public final class Paging {
    private Paging() {}

    public static Pageable of(Integer page, Integer offset, int limit, String sort, Set<String> allowed) {
        if (page != null && offset != null) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "PARAMS_NOT_VALID");   // il faut choisir
        }
        Sort order = parseSort(sort, allowed);
        return offset != null ? new OffsetRequest(offset, limit, order)
                : PageRequest.of(page == null ? 0 : page, limit, order);
    }

    private static Sort parseSort(String sort, Set<String> allowed) {
        List<Sort.Order> orders = new ArrayList<>();
        for (String field : sort.split(",")) {
            boolean desc = field.trim().startsWith("-");
            String name = field.trim().substring(desc ? 1 : 0);
            if (!allowed.contains(name)) {
                throw new ApiException(HttpStatus.BAD_REQUEST, "PARAMS_NOT_VALID");
            }
            orders.add(desc ? Sort.Order.desc(name) : Sort.Order.asc(name));
        }
        orders.add(Sort.Order.asc("id"));   // ordre stable d'une page à l'autre en cas d'égalité
        return Sort.by(orders);
    }

    /** Page qui commence à n'importe quelle position, pas seulement un multiple de limit. */
    static class OffsetRequest extends PageRequest {
        private final long offset;

        OffsetRequest(long offset, int limit, Sort sort) {
            super((int) (offset / limit), limit, sort);
            this.offset = offset;
        }

        @Override public long getOffset() { return offset; }
        @Override public boolean equals(Object o) { return super.equals(o) && ((OffsetRequest) o).offset == offset; }
        @Override public int hashCode() { return 31 * super.hashCode() + Long.hashCode(offset); }
    }
}
