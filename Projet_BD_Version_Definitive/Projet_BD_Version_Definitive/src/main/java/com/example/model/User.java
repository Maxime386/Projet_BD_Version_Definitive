package com.example.model;

import java.util.List;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;


public class User {

    private Integer id;
    private String nom;
    private String prenom;
    private String email;
    private String password;
    private LocalDateTime dateCreation;

    private List<String> achats = new ArrayList<>();

    public User() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getDateCreation() {
        if (dateCreation == null) return "Date inconnue";
        return dateCreation.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }
    // AJOUT : getter brut qui renvoie le LocalDateTime, pratique pour le mapper SQL.
    public LocalDateTime getDateCreationRaw() { return dateCreation; }
    public void setDateCreation(LocalDateTime dateCreation) { this.dateCreation = dateCreation; }
    public List<String> getAchats() { return achats; }
    public void setAchats(List<String> achats) { this.achats = achats; }
}
