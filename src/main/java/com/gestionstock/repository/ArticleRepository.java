package com.gestionstock.repository;

import com.gestionstock.entity.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long> {

    @Query("SELECT a FROM Article a WHERE a.categorie = :categorie")
    List<Article> findByCategorie(@Param("categorie") String categorie);

    @Query("SELECT a FROM Article a WHERE a.stock <= a.seuilAlerte")
    List<Article> findCriticalStockArticles();

    @Query("SELECT DISTINCT a.categorie FROM Article a WHERE a.categorie IS NOT NULL")
    List<String> findDistinctCategories();

    @Query("SELECT COALESCE(SUM(a.stock), 0) FROM Article a")
    Long sumAllStock();

    @Query("SELECT COUNT(a) FROM Article a WHERE a.stock <= a.seuilAlerte")
    Long countCriticalStockArticles();
}
