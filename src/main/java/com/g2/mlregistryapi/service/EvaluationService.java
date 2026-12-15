package com.g2.mlregistryapi.service;

import com.g2.mlregistryapi.dto.*;
import com.g2.mlregistryapi.exception.ApiException;
import com.g2.mlregistryapi.model.Evaluation;
import com.g2.mlregistryapi.model.MlModel;
import com.g2.mlregistryapi.model.User;
import com.g2.mlregistryapi.repository.EvaluationRepository;
import com.g2.mlregistryapi.repository.MlModelRepository;
import com.g2.mlregistryapi.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class EvaluationService {

    private static final Sort BY_DATE = Sort.by("publishDate").descending();

    private final EvaluationRepository evaluationRepository;
    private final MlModelRepository modelRepository;
    private final UserRepository userRepository;

    public EvaluationService(EvaluationRepository evaluationRepository,
                             MlModelRepository modelRepository,
                             UserRepository userRepository) {
        this.evaluationRepository = evaluationRepository;
        this.modelRepository = modelRepository;
        this.userRepository = userRepository;
    }

    // LISTE de toutes les évaluations
    public ListResponse<EvaluationResponse> list(int page, int limit) {
        return toList(evaluationRepository.findAll(PageRequest.of(page, limit, BY_DATE)), page, limit);
    }

    // LISTE PAR MODÈLE
    public ListResponse<EvaluationResponse> listByModel(String modelId, int page, int limit) {
        if (!modelRepository.existsById(modelId)) {
            throw new ApiException(HttpStatus.NOT_FOUND, "RESOURCE_NOT_FOUND");
        }
        return toList(evaluationRepository.findByModelId(modelId, PageRequest.of(page, limit, BY_DATE)), page, limit);
    }

    // LISTE PAR UTILISATEUR (évaluations qu'il a publiées)
    public ListResponse<EvaluationResponse> listByUser(String userId, int page, int limit) {
        if (!userRepository.existsById(userId)) {
            throw new ApiException(HttpStatus.NOT_FOUND, "RESOURCE_NOT_FOUND");
        }
        return toList(evaluationRepository.findByAuthorId(userId, PageRequest.of(page, limit, BY_DATE)), page, limit);
    }

    // CRÉATION
    public EvaluationResponse create(EvaluationCreateRequest req) {
        User author = userRepository.findById(req.author())
                .orElseThrow(() -> new ApiException(HttpStatus.BAD_REQUEST, "BODY_NOT_VALID"));
        MlModel model = modelRepository.findById(req.model())
                .orElseThrow(() -> new ApiException(HttpStatus.BAD_REQUEST, "BODY_NOT_VALID"));

        Evaluation e = new Evaluation();
        e.setMetric(req.metric());
        e.setValue(req.value());
        e.setDatasetName(req.datasetName());
        e.setComment(req.comment());
        e.setAuthor(author);
        e.setModel(model);
        return EvaluationResponse.from(evaluationRepository.save(e));
    }

    // SUPPRESSION
    public String delete(String id) {
        Evaluation e = evaluationRepository.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "RESOURCE_NOT_FOUND"));
        evaluationRepository.delete(e);
        return id;
    }

    private ListResponse<EvaluationResponse> toList(Page<Evaluation> p, int page, int limit) {
        return new ListResponse<>(p.getContent().stream().map(EvaluationResponse::from).toList(),
                p.getTotalElements(), page, limit);
    }
}