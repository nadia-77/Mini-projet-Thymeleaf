package com.gestionstock.controller;

import com.gestionstock.entity.Fournisseur;
import com.gestionstock.service.FournisseurService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/fournisseurs")
@RequiredArgsConstructor
public class FournisseurController {

    private final FournisseurService fournisseurService;

    @GetMapping
    public String listFournisseurs(Model model) {
        model.addAttribute("fournisseurs", fournisseurService.getAllFournisseurs());
        return "fournisseurs/list";
    }

    @GetMapping("/nouveau")
    public String showCreateForm(Model model) {
        model.addAttribute("fournisseur", new Fournisseur());
        return "fournisseurs/form";
    }

    @GetMapping("/modifier/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Fournisseur fournisseur = fournisseurService.getFournisseurById(id)
                .orElseThrow(() -> new IllegalArgumentException("Fournisseur non trouvé avec l'id : " + id));
        model.addAttribute("fournisseur", fournisseur);
        return "fournisseurs/form";
    }

    @PostMapping("/enregistrer")
    public String saveFournisseur(@ModelAttribute("fournisseur") Fournisseur fournisseur) {
        fournisseurService.saveFournisseur(fournisseur);
        return "redirect:/fournisseurs";
    }

    @GetMapping("/supprimer/{id}")
    public String deleteFournisseur(@PathVariable("id") Long id) {
        fournisseurService.deleteFournisseur(id);
        return "redirect:/fournisseurs";
    }
}
