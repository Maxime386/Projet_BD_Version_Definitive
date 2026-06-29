package com.example.controller;

import com.example.model.Administrateur;
import com.example.model.User;
import com.example.repository.AchatAnnonceRepository;
import com.example.repository.AdministrateurRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Arrays;
import java.util.List;

@Controller
public class ComptaController {

    @Autowired
    private AdministrateurRepository administrateurRepository;

    @Autowired
    private AchatAnnonceRepository achatAnnonceRepository;

    private static final List<String> NOMS_MOIS = Arrays.asList(
        "Janvier", "Février", "Mars", "Avril", "Mai", "Juin",
        "Juillet", "Août", "Septembre", "Octobre", "Novembre", "Décembre"
    );

    @GetMapping("/comptabilite")
    public String comptabilite(@RequestParam(required = false) Integer annee,
                               HttpSession session, Model model) {
        
        //on vérifie d'abord si c'est un user ou un admin

        User user = (User) session.getAttribute("userConnecte");
        if (user == null) {
            return "redirect:/login";
        }

        // Doit être un administrateur
        Administrateur admin = administrateurRepository.findById(user.getId());
        if (admin == null) {
            return "redirect:/catalogue?error=acces_admin_refuse";
        }

        // ... et UNIQUEMENT du service comptabilité (gestion_financiere) ou super_admin
        String niveau = admin.getNiveau_acces();
        boolean autorise = "gestion_financiere".equals(niveau) || "super_admin".equals(niveau);
        if (!autorise) {
            return "redirect:/catalogue?error=acces_compta_refuse";
        }

        model.addAttribute("nomsMois", NOMS_MOIS);

        // Si une année a été saisie, on calcule le rapport
        if (annee != null) {
            double[] mois = achatAnnonceRepository.chiffreAffairesMensuel(annee);
            double total = achatAnnonceRepository.chiffreAffairesAnnuel(annee);

            // Maximum mensuel (pour dimensionner les barres dans la vue)
            double max = 0.0;
            for (double m : mois) if (m > max) max = m;
        
            // pour thymeleaf
            model.addAttribute("annee", annee);
            model.addAttribute("caMensuel", mois);
            model.addAttribute("caAnnuel", total);
            model.addAttribute("maxMensuel", max);
        }

        return "comptabilite";
    }
}
