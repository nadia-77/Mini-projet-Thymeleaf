package com.gestionstock.controller;

import com.gestionstock.entity.Article;
import com.gestionstock.service.ArticleService;
import com.gestionstock.service.FournisseurService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/articles")
@RequiredArgsConstructor
public class ArticleController {

    private final ArticleService articleService;
    private final FournisseurService fournisseurService;

    @GetMapping
    public String listArticles(@RequestParam(name = "categorie", required = false) String categorie,
                             @RequestParam(name = "filtreStock", required = false) String filtreStock,
                             Model model) {
        List<Article> articles;
        if ("critical".equalsIgnoreCase(filtreStock)) {
            articles = articleService.getCriticalArticles();
        } else if (categorie != null && !categorie.trim().isEmpty()) {
            articles = articleService.getArticlesByCategorie(categorie);
        } else {
            articles = articleService.getAllArticles();
        }

        model.addAttribute("articles", articles);
        model.addAttribute("categories", articleService.getAllCategories());
        model.addAttribute("selectedCategorie", categorie);
        model.addAttribute("selectedFiltreStock", filtreStock);
        return "articles/list";
    }

    @GetMapping("/nouveau")
    public String showCreateForm(Model model) {
        model.addAttribute("article", new Article());
        model.addAttribute("fournisseurs", fournisseurService.getAllFournisseurs());
        return "articles/form";
    }

    @GetMapping("/modifier/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Article article = articleService.getArticleById(id)
                .orElseThrow(() -> new IllegalArgumentException("Article non trouvé avec l'id : " + id));
        model.addAttribute("article", article);
        model.addAttribute("fournisseurs", fournisseurService.getAllFournisseurs());
        return "articles/form";
    }

    @PostMapping("/enregistrer")
    public String saveArticle(@ModelAttribute("article") Article article) {
        articleService.saveArticle(article);
        return "redirect:/articles";
    }

    @GetMapping("/supprimer/{id}")
    public String deleteArticle(@PathVariable("id") Long id) {
        articleService.deleteArticle(id);
        return "redirect:/articles";
    }
}
