package com.g2.mlregistryapi.service;

import com.g2.mlregistryapi.dto.ListResponse;
import com.g2.mlregistryapi.repository.MlModelRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TagService {

    private final MlModelRepository modelRepository;

    public TagService(MlModelRepository modelRepository) {
        this.modelRepository = modelRepository;
    }

    public ListResponse<String> list(int page, int limit) {
        List<String> all = modelRepository.findAllTags();
        int from = Math.min(page * limit, all.size());
        int to = Math.min(from + limit, all.size());
        return new ListResponse<>(all.subList(from, to), all.size(), page, limit);
    }
}