package com.example.model;

/*
 CHANGEMENT : suppression de @Entity, @Id, @GeneratedValue, @OneToOne, @JoinColumn.
 - La relation OneToOne avec Vehicule était traduite par Hibernate en un JOIN
   automatique. Désormais, c'est notre RowMapper dans AnnonceRepository
   qui construit l'objet Vehicule (avec sa Marque, etc.) à partir
   d'un SELECT joint annonce + vehicule + marque + moteur.
*/
public class Annonce {

    private Integer id_annonce;
    private String date_publication;
    private double prix_actuel;
    private String statut;
    private int id_admin;

    private Vehicule vehicule;    // rempli par jointure SQL
    private int id_vehicule;      // valeur brute de la FK (pratique pour les INSERT)
    private String photo;

    public Annonce() {}

    public Integer getID_annonce() { return id_annonce; }
    public void setID_annonce(Integer id_annonce) { this.id_annonce = id_annonce; }

    public int getID_admin() { return id_admin; }
    public void setID_admin(int id_admin) { this.id_admin = id_admin; }

    public String getDate_publication() { return date_publication; }
    public void setDate_publication(String date_publication) { this.date_publication = date_publication; }

    public double getPrix_actuel() { return prix_actuel; }
    public void setPrix_actuel(double prix_actuel) { this.prix_actuel = prix_actuel; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public Vehicule getVehicule() { return vehicule; }
    public void setVehicule(Vehicule vehicule) { this.vehicule = vehicule; }

    public int getId_vehicule() { return id_vehicule; }
    public void setId_vehicule(int id_vehicule) { this.id_vehicule = id_vehicule; }

    public String getPhoto() { return photo; }
    public void setPhoto(String photo) { this.photo = photo; }
}
