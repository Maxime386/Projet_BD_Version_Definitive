package com.example.model;


public class Vehicule {

    private Integer id_vehicule;
    private String modele;
    private int annee;
    private int kilometrage;

    private Marque marque;     // rempli par jointure SQL
    private Moteur moteur;     // idem (on en profite pour exposer l'objet complet)
    private int id_marque;     // valeur brute de la FK (pratique pour les INSERT)
    private int id_moteur;     // valeur brute de la FK
    private String photo;

    public Vehicule() {}

    public Integer getID_vehicule() { return id_vehicule; }
    public void setID_vehicule(int id_vehicule) { this.id_vehicule = id_vehicule; }

    public String getModele() { return modele; }
    public void setModele(String modele) { this.modele = modele; }

    public int getAnnee() { return annee; }
    public void setAnnee(int annee) { this.annee = annee; }

    public int getKilometrage() { return kilometrage; }
    public void setKilometrage(int kilometrage) { this.kilometrage = kilometrage; }

    public Marque getMarque() { return marque; }
    public void setMarque(Marque marque) { this.marque = marque; }

    public Moteur getMoteur() { return moteur; }
    public void setMoteur(Moteur moteur) { this.moteur = moteur; }

    public int getId_marque() { return id_marque; }
    public void setId_marque(int id_marque) { this.id_marque = id_marque; }

    public int getId_moteur() { return id_moteur; }
    public void setID_moteur(int id_moteur) { this.id_moteur = id_moteur; }

    public String getPhoto() { return photo; }
    public void setPhoto(String photo) { this.photo = photo; }
}
