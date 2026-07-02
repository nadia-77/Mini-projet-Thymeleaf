package com.gestionstock.repository;

import com.gestionstock.entity.Mouvement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface MouvementRepository extends JpaRepository<Mouvement, Long> {

    List<Mouvement> findByType(String type);

    List<Mouvement> findByDateMvtBetween(LocalDate startDate, LocalDate endDate);

    List<Mouvement> findByTypeAndDateMvtBetween(String type, LocalDate startDate, LocalDate endDate);

    @Query("SELECT COUNT(m) FROM Mouvement m WHERE m.article.id = :articleId")
    Long countByArticleId(@Param("articleId") Long articleId);
    
    List<Mouvement> findByArticleIdOrderByIdDesc(Long articleId);
}
