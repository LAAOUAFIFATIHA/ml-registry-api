package com.g2.mlregistryapi.service;

import com.g2.mlregistryapi.dto.*;
import com.g2.mlregistryapi.exception.ApiException;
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
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MlModelService {

    private static final Sort BY_DATE = Sort.by("publishDate").descending();

    private final MlModelRepository modelRepository;
    private final UserRepository userRepository;
    private final EvaluationRepository evaluationRepository;

    public MlModelService(MlModelRepository modelRepository, UserRepository userRepository,
                          EvaluationRepository evaluationRepository) {
        this.modelRepository = modelRepository;
        this.userRepository = userRepository;
        this.evaluationRepository = evaluationRepository;
    }

    // LISTE de tous les modèles
    public ListResponse<ModelPreview> list(int page, int limit) {
        return toList(modelRepository.findAll(PageRequest.of(page, limit, BY_DATE)), page, limit);
    }

    // LISTE PAR UTILISATEUR
    public ListResponse<ModelPreview> listByUser(String userId, int page, int limit) {
        if (!userRepository.existsById(userId)) {
            throw new ApiException(HttpStatus.NOT_FOUND, "RESOURCE_NOT_FOUND");
        }
        return toList(modelRepository.findByOwnerId(userId, PageRequest.of(page, limit, BY_DATE)), page, limit);
    }

    // LISTE PAR TAG
    public ListResponse<ModelPreview> listByTag(String tag, int page, int limit) {
        return toList(modelRepository.findByTag(tag.trim().toLowerCase(),
                PageRequest.of(page, limit, BY_DATE)), page, limit);
    }

    // CONSULTATION
    public ModelFull getById(String id) {
        return ModelFull.from(findModel(id));
    }

    // CRÉATION
    public ModelFull create(ModelCreateRequest req) {
        User owner = userRepository.findById(req.owner())
                .orElseThrow(() -> new ApiException(HttpStatus.BAD_REQUEST, "BODY_NOT_VALID"));
        MlModel m = new MlModel();
        m.setName(req.name());
        m.setDescription(req.description());
        m.setFramework(req.framework());
        m.setVersion(req.version());
        m.setArtifactUrl(req.artifactUrl());
        m.setDownloads(0);
        m.setTags(cleanTags(req.tags()));
        m.setOwner(owner);
        return ModelFull.from(modelRepository.save(m));
    }

    // MISE À JOUR partielle
    public ModelFull update(String id, ModelUpdateRequest req) {
        if (req.owner() != null) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "BODY_NOT_VALID");
        }
        MlModel m = findModel(id);
        if (req.name() != null) m.setName(req.name());
        if (req.description() != null) m.setDescription(req.description());
        if (req.framework() != null) m.setFramework(req.framework());
        if (req.version() != null) m.setVersion(req.version());
        if (req.artifactUrl() != null) m.setArtifactUrl(req.artifactUrl());
        if (req.downloads() != null) m.setDownloads(req.downloads());
        if (req.tags() != null) m.setTags(cleanTags(req.tags()));
        return ModelFull.from(modelRepository.save(m));
    }

    // SUPPRESSION : d'abord les évaluations du modèle, puis le modèle
    @Transactional
    public String delete(String id) {
        MlModel m = findModel(id);
        evaluationRepository.deleteAll(evaluationRepository.findAllByModelId(id));
        modelRepository.delete(m);
        return id;
    }

    // --- méthodes utilitaires ---

    private MlModel findModel(String id) {
        return modelRepository.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "RESOURCE_NOT_FOUND"));
    }

    private List<String> cleanTags(List<String> tags) {
        if (tags == null) return new ArrayList<>();
        return tags.stream()
                .filter(t -> t != null && !t.isBlank())
                .map(t -> t.trim().toLowerCase())
                .distinct()
                .collect(Collectors.toCollection(ArrayList::new));
    }

    private ListResponse<ModelPreview> toList(Page<MlModel> p, int page, int limit) {
        return new ListResponse<>(p.getContent().stream().map(ModelPreview::from).toList(),
                p.getTotalElements(), page, limit);
    }
}