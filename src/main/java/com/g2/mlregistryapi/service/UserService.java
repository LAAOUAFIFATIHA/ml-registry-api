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
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final MlModelRepository mlModelRepository;
    private final EvaluationRepository evaluationRepository;

    public UserService(UserRepository userRepository, MlModelRepository mlModelRepository,
                       EvaluationRepository evaluationRepository) {
        this.userRepository = userRepository;
        this.mlModelRepository = mlModelRepository;
        this.evaluationRepository = evaluationRepository;
    }

    // LISTE paginée, triée par date d'inscription (plus récents d'abord)
    public ListResponse<UserPreview> list(int page, int limit) {
        Page<User> result = userRepository.findAll(
                PageRequest.of(page, limit, Sort.by("registerDate").descending()));
        return new ListResponse<>(
                result.getContent().stream().map(UserPreview::from).toList(),
                result.getTotalElements(), page, limit);
    }

    // CONSULTATION par id
    public UserFull getById(String id) {
        return UserFull.from(findUser(id));
    }

    // CRÉATION
    public UserFull create(UserCreateRequest req) {
        if (userRepository.existsByEmail(req.email())) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "BODY_NOT_VALID");
        }
        User u = new User();
        u.setTitle(req.title() == null ? "" : req.title());
        u.setFirstName(req.firstName());
        u.setLastName(req.lastName());
        u.setEmail(req.email());
        u.setOrganization(req.organization());
        u.setDateOfBirth(req.dateOfBirth());
        u.setPhone(req.phone());
        u.setPicture(req.picture());
        u.setLocation(req.location());
        return UserFull.from(userRepository.save(u));
    }

    // MISE À JOUR partielle : seuls les champs envoyés changent
    public UserFull update(String id, UserUpdateRequest req) {
        if (req.email() != null) {   // modification de l'email interdite
            throw new ApiException(HttpStatus.BAD_REQUEST, "BODY_NOT_VALID");
        }
        User u = findUser(id);
        if (req.title() != null) u.setTitle(req.title());
        if (req.firstName() != null) u.setFirstName(req.firstName());
        if (req.lastName() != null) u.setLastName(req.lastName());
        if (req.organization() != null) u.setOrganization(req.organization());
        if (req.dateOfBirth() != null) u.setDateOfBirth(req.dateOfBirth());
        if (req.phone() != null) u.setPhone(req.phone());
        if (req.picture() != null) u.setPicture(req.picture());
        if (req.location() != null) u.setLocation(req.location());
        return UserFull.from(userRepository.save(u));
    }

    // SUPPRESSION EN CASCADE : les "enfants" d'abord, puis l'utilisateur
    @Transactional
    public String delete(String id) {
        User u = findUser(id);
        // 1. les évaluations écrites par cet utilisateur
        evaluationRepository.deleteAll(evaluationRepository.findAllByAuthorId(id));
        // 2. les évaluations faites sur ses modèles (par d'autres utilisateurs)
        List<MlModel> models = mlModelRepository.findAllByOwnerId(id);
        for (MlModel m : models) {
            evaluationRepository.deleteAll(evaluationRepository.findAllByModelId(m.getId()));
        }
        // 3. ses modèles
        mlModelRepository.deleteAll(models);
        // 4. l'utilisateur lui-même
        userRepository.delete(u);
        return id;
    }

    // Méthode utilitaire : trouve l'utilisateur ou renvoie 404
    private User findUser(String id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "RESOURCE_NOT_FOUND"));
    }
}