package com.example.model;


public class Gestion_usage {

    private Integer id_usage;
    private double consomation_moyenne;
    private int autonomie;
    private double taxes_annuelles;
    private int chevaux_fiscaux;
    private int id_vehicule;

    public Gestion_usage() {}

    public Integer getID_usage() { return id_usage; }
    public void setID_usage(int id_usage) { this.id_usage = id_usage; }

    public double getConsomation_moyenne() { return consomation_moyenne; }
    public void setConsomation_moyenne(double consomation_moyenne) { this.consomation_moyenne = consomation_moyenne; }

    public int getAutonomie() { return autonomie; }
    public void setAutonomie(int autonomie) { this.autonomie = autonomie; }

    // CORRECTION : getTaxes_annuellles (3 l) → getTaxes_annuelles (2 l)
    public double getTaxes_annuelles() { return taxes_annuelles; }
    public void setTaxes_annuelles(double taxes_annuelles) { this.taxes_annuelles = taxes_annuelles; }

    public int getChevaux_fiscaux() { return chevaux_fiscaux; }
    public void setChevaux_fiscaux(int chevaux_fiscaux) { this.chevaux_fiscaux = chevaux_fiscaux; }

    // CORRECTION : getID_vehicules (pluriel) → getID_vehicule (singulier)
    public int getID_vehicule() { return id_vehicule; }
    public void setID_vehicule(int id_vehicule) { this.id_vehicule = id_vehicule; }
}
