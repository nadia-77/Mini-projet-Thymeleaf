package com.gestionstock.service;

import com.gestionstock.entity.Article;
import com.gestionstock.entity.Mouvement;
import com.gestionstock.repository.ArticleRepository;
import com.gestionstock.repository.MouvementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MouvementService {

    private final MouvementRepository mouvementRepository;
    private final ArticleRepository articleRepository;

    public List<Mouvement> getAllMouvements() {
        return mouvementRepository.findAll();
    }

    public Optional<Mouvement> getMouvementById(Long id) {
        return mouvementRepository.findById(id);
    }

    @Transactional
    public Mouvement saveMouvement(Mouvement mouvement) {
        // Enforce date if null
        if (mouvement.getDateMvt() == null) {
            mouvement.setDateMvt(LocalDate.now());
        }

        // Fetch the article to update stock
        Article article = articleRepository.findById(mouvement.getArticle().getId())
                .orElseThrow(() -> new IllegalArgumentException("Article non trouvé avec l'id : " + mouvement.getArticle().getId()));

        int quantity = mouvement.getQuantite();
        if ("ENTREE".equalsIgnoreCase(mouvement.getType())) {
            article.setStock(article.getStock() + quantity);
        } else if ("SORTIE".equalsIgnoreCase(mouvement.getType())) {
            // Basic check to prevent negative stocks if necessary, or just subtract.
            // Let's allow it but we can log or just subtract
            article.setStock(article.getStock() - quantity);
        } else {
            throw new IllegalArgumentException("Type de mouvement invalide: " + mouvement.getType());
        }

        // Save article first (optional due to dirty checking but safe)
        articleRepository.save(article);

        // Save movement
        mouvement.setArticle(article);
        return mouvementRepository.save(mouvement);
    }

    public List<Mouvement> filterMouvements(String type, LocalDate start, LocalDate end) {
        if (type != null && !type.isEmpty() && start != null && end != null) {
            return mouvementRepository.findByTypeAndDateMvtBetween(type.toUpperCase(), start, end);
        } else if (type != null && !type.isEmpty()) {
            return mouvementRepository.findByType(type.toUpperCase());
        } else if (start != null && end != null) {
            return mouvementRepository.findByDateMvtBetween(start, end);
        } else {
            return mouvementRepository.findAll();
        }
    }

    public long countAvoidedStockouts() {
        long avoidedStockouts = 0;
        List<Article> articles = articleRepository.findAll();
        for (Article article : articles) {
            List<Mouvement> movements = mouvementRepository.findByArticleIdOrderByIdDesc(article.getId());
            int currentStock = article.getStock();
            int seuil = article.getSeuilAlerte() != null ? article.getSeuilAlerte() : 0;

            for (Mouvement m : movements) {
                if ("ENTREE".equalsIgnoreCase(m.getType())) {
                    int stockBefore = currentStock - m.getQuantite();
                    if (stockBefore <= seuil) {
                        avoidedStockouts++;
                    }
                    currentStock = stockBefore;
                } else if ("SORTIE".equalsIgnoreCase(m.getType())) {
                    int stockBefore = currentStock + m.getQuantite();
                    currentStock = stockBefore;
                }
            }
        }
        return avoidedStockouts;
    }
    
    public Long countMovementsForArticle(Long articleId) {
        return mouvementRepository.countByArticleId(articleId);
    }
}
