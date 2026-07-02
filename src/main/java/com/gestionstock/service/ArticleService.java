package com.gestionstock.service;

import com.gestionstock.entity.Article;
import com.gestionstock.repository.ArticleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ArticleService {

    private final ArticleRepository articleRepository;

    public List<Article> getAllArticles() {
        return articleRepository.findAll();
    }

    public Optional<Article> getArticleById(Long id) {
        return articleRepository.findById(id);
    }

    public Article saveArticle(Article article) {
        // If stock is null, initialize to 0
        if (article.getStock() == null) {
            article.setStock(0);
        }
        if (article.getSeuilAlerte() == null) {
            article.setSeuilAlerte(0);
        }
        return articleRepository.save(article);
    }

    public void deleteArticle(Long id) {
        articleRepository.deleteById(id);
    }

    public List<Article> getArticlesByCategorie(String categorie) {
        return articleRepository.findByCategorie(categorie);
    }

    public List<Article> getCriticalArticles() {
        return articleRepository.findCriticalStockArticles();
    }

    public List<String> getAllCategories() {
        return articleRepository.findDistinctCategories();
    }

    public Long getTotalStock() {
        return articleRepository.sumAllStock();
    }

    public Long getCriticalArticlesCount() {
        return articleRepository.countCriticalStockArticles();
    }
}
