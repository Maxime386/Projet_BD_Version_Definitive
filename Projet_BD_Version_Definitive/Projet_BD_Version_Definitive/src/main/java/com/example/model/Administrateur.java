package com.example.model;

public class Administrateur {

    private Integer id_user;
    private String niveau_acces;
    private User user;

    public Administrateur() {}

    public Integer getId_user() { return id_user; }
    public void setId_user(Integer id_user){ this.id_user = id_user;}
    public void setNiveau_acces(String niveau_acces) { this.niveau_acces = niveau_acces; }
    public String getNiveau_acces() { return niveau_acces; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}
