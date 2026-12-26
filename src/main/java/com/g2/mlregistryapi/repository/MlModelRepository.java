package com.g2.mlregistryapi.repository;

import com.g2.mlregistryapi.model.MlModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface MlModelRepository extends JpaRepository<MlModel, String>, JpaSpecificationExecutor<MlModel> {

    // Modèles d'un utilisateur, avec pagination
    Page<MlModel> findByOwnerId(String ownerId, Pageable pageable);

    // Tous les modèles d'un utilisateur, sans pagination (utile pour la suppression en cascade)
    List<MlModel> findAllByOwnerId(String ownerId);

    // Modèles qui ont un tag donné
    @Query("SELECT m FROM MlModel m WHERE :tag MEMBER OF m.tags")
    Page<MlModel> findByTag(@Param("tag") String tag, Pageable pageable);

    // Tous les tags existants, sans doublons, triés
    @Query("SELECT DISTINCT t FROM MlModel m JOIN m.tags t ORDER BY t")
    List<String> findAllTags();
}