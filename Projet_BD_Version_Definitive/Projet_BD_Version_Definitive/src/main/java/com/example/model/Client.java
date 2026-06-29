package com.example.model;

/*
 CHANGEMENT : on enlève @Entity, @Table, @Id, @Column, @OneToOne, @MapsId, @JoinColumn.
 - Le lien "private User user" qui était matérialisé par @OneToOne + @MapsId
   n'a plus aucun sens automatique : il n'y aura pas de jointure générée.
 - On garde le champ pour les cas où on veut associer un objet User à un Client
   en mémoire (ex. dans le ClientRepository après un SELECT joint).
*/
public class Client {

    private Integer idUser;
    private double soldeVirtuel = 0.0;
    private User user;  // Rempli "à la main" si on fait une jointure utilisateur+client.

    public Client() {}

    public Integer getIdUser() { return idUser; }
    public void setIdUser(Integer idUser) { this.idUser = idUser; }
    public double getSoldeVirtuel() { return soldeVirtuel; }
    public void setSoldeVirtuel(double soldeVirtuel) { this.soldeVirtuel = soldeVirtuel; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}
