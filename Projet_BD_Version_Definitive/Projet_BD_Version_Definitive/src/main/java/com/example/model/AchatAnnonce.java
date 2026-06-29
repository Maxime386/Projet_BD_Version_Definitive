package com.example.model;

/*
 CHANGEMENT : suppression de @Entity, @Table, @Id, @Column, @ManyToOne, @OneToOne,
 @MapsId, @JoinColumn.
 - On garde Client et Annonce comme objets imbriqués pour les remplir
   à la main si on fait un SELECT joint, mais on conserve aussi les
   FK brutes id_client / id_annonce pour les écritures (INSERT).
*/
public class AchatAnnonce {

    private int id_annonce;
    private int id_client;
    private String date_achat;

    private Client client;     // rempli par jointure si besoin
    private Annonce annonce;   // idem

    public AchatAnnonce() {}

    public int getId_annonce() { return id_annonce; }
    public void setId_annonce(int id_annonce) { this.id_annonce = id_annonce; }

    public int getId_client() { return id_client; }
    public void setId_client(int id_client) { this.id_client = id_client; }

    public String getDate_achat() { return date_achat; }
    public void setDate_achat(String date_achat) { this.date_achat = date_achat; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }

    public Annonce getAnnonce() { return annonce; }
    public void setAnnonce(Annonce annonce) { this.annonce = annonce; }
}
