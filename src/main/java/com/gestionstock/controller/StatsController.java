package com.gestionstock.controller;

import com.gestionstock.entity.Article;
import com.gestionstock.service.ArticleService;
import com.gestionstock.service.MouvementService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class StatsController {

    private final ArticleService articleService;
    private final MouvementService mouvementService;

    public static record ArticleRotationDto(Article article, long movementCount, double rotation) {}

    @GetMapping("/")
    public String index() {
        return "redirect:/stats";
    }

    @GetMapping("/stats")
    public String showStats(Model model) {
        Long totalStock = articleService.getTotalStock();
        Long criticalStockCount = articleService.getCriticalArticlesCount();
        long avoidedStockouts = mouvementService.countAvoidedStockouts();

        List<Article> articles = articleService.getAllArticles();
        List<ArticleRotationDto> rotations = new ArrayList<>();
        for (Article a : articles) {
            Long movementCount = mouvementService.countMovementsForArticle(a.getId());
            double rotationVal = 0.0;
            if (a.getStock() != null && a.getStock() > 0) {
                rotationVal = (double) movementCount / a.getStock();
            } else {
                rotationVal = (double) movementCount;
            }

            rotationVal = Math.round(rotationVal * 100.0) / 100.0;
            rotations.add(new ArticleRotationDto(a, movementCount, rotationVal));
        }

        model.addAttribute("totalStock", totalStock);
        model.addAttribute("criticalStockCount", criticalStockCount);
        model.addAttribute("avoidedStockouts", avoidedStockouts);
        model.addAttribute("rotations", rotations);

        return "stats/index";
    }
}
