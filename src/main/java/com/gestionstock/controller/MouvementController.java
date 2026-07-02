package com.gestionstock.controller;

import com.gestionstock.entity.Mouvement;
import com.gestionstock.service.ArticleService;
import com.gestionstock.service.MouvementService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/mouvements")
@RequiredArgsConstructor
public class MouvementController {

    private final MouvementService mouvementService;
    private final ArticleService articleService;

    @GetMapping
    public String listMouvements(
            @RequestParam(name = "type", required = false) String type,
            @RequestParam(name = "startDate", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(name = "endDate", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            Model model) {

        List<Mouvement> mouvements = mouvementService.filterMouvements(type, startDate, endDate);
        model.addAttribute("mouvements", mouvements);
        model.addAttribute("selectedType", type);
        model.addAttribute("startDate", startDate);
        model.addAttribute("endDate", endDate);
        return "mouvements/list";
    }

    @GetMapping("/nouveau")
    public String showCreateForm(Model model) {
        Mouvement mouvement = new Mouvement();
        mouvement.setDateMvt(LocalDate.now()); // Set default date to today
        model.addAttribute("mouvement", mouvement);
        model.addAttribute("articles", articleService.getAllArticles());
        return "mouvements/form";
    }

    @PostMapping("/enregistrer")
    public String saveMouvement(@ModelAttribute("mouvement") Mouvement mouvement) {
        mouvementService.saveMouvement(mouvement);
        return "redirect:/mouvements";
    }
}
