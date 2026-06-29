package com.example.model;


public class Performance {

    private Integer id_perf;
    private int vitesse_pointe;
    private double rapport_poids_puissance;
    private int id_vehicule;

    public Performance() {}

    public Integer getID_perf() { return id_perf; }
    public void setID_perf(int id_perf) { this.id_perf = id_perf; }

    public int getVitesse_pointe() { return vitesse_pointe; }
    public void setVitesse_pointe(int vitesse_pointe) { this.vitesse_pointe = vitesse_pointe; }

    public double getRapport_poids_puissance() { return rapport_poids_puissance; }
    public void setRapport_poids_puissance(double rapport_poids_puissance) { this.rapport_poids_puissance = rapport_poids_puissance; }

    public int getId_vehicule() { return id_vehicule; }
    public void setId_vehicule(int id_vehicule) { this.id_vehicule = id_vehicule; }
}
