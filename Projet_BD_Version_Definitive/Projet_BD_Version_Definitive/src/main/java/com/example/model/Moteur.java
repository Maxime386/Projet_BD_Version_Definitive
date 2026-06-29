package com.example.model;


public class Moteur {

    private Integer id_moteur;
    private String type_motorisation;
    private String architecture;

    public Moteur() {}

    public Integer getID_moteur() { return id_moteur; }
    public void setID_moteur(int id_moteur) { this.id_moteur = id_moteur; }

    public String getType_motorisation() { return type_motorisation; }
    public void setType_motorisation(String type_motorisation) { this.type_motorisation = type_motorisation; }

    public String getArchitecture() { return architecture; }
    public void setArchitecture(String architecture) { this.architecture = architecture; }
}
