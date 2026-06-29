package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import java.util.List;
import java.util.stream.Collectors;

import com.example.model.Annonce;
import com.example.repository.AnnonceRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

/*
 RAS sur ce contrôleur : il n'utilise que repository.findAll()
 (que notre AnnonceRepository en JdbcTemplate fournit toujours).
 Les appels chaînés a.getVehicule().getMarque().getNom_marque() fonctionnent
 grâce à la jointure et au RowMapper qu'on a définis dans AnnonceRepository.
*/
@Controller
public class VehiculeController {

    @Autowired
    private AnnonceRepository repository;

    @GetMapping("/catalogue")
    public String afficheCatalogue(Model model) {
        List<Annonce> annonces = repository.findAll();
        model.addAttribute("annonces", annonces);
        return "Catalogue";
    }

    @GetMapping("/api/annonces")
    @ResponseBody
    public List<Annonce> rechercheAnnonces(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) Double prixMax) {

        List<Annonce> annonces = repository.findAll();

        return annonces.stream()
            .filter(a -> {
                if (q == null || q.isBlank()) return true;

                String recherche = q.toLowerCase();

                if (a.getVehicule() == null) return false;

                String modele = a.getVehicule().getModele() != null
                    ? a.getVehicule().getModele().toLowerCase()
                    : "";

                String nomMarque = (a.getVehicule().getMarque() != null)
                                ? a.getVehicule().getMarque().getNom_marque().toLowerCase()
                                : "";

                return modele.contains(recherche) || nomMarque.contains(recherche);
            })
            .filter(a -> prixMax == null || a.getPrix_actuel() <= prixMax)
            .collect(Collectors.toList());
    }
}
