package com.example.controller;

import com.example.model.Annonce;
import com.example.repository.AnnonceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AnnonceController {

    @Autowired
    private AnnonceRepository annonceRepository;

    @GetMapping("/annonce/{id}")
    public String detail(@PathVariable int id, Model model) {
        Annonce annonce = annonceRepository.findById(id);
        model.addAttribute("annonce", annonce);
        return "Detail";
    }
}
