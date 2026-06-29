package com.example.DTO;


// C'est quoi un DTO ? C'est une classe qui transporte du HTML vers le SPRING les données (vu au cours et en TP) //
public class AchatRequest {
    private Integer idClient;
    private Integer idAnnonce;

    // Getters and setters
    public Integer getIdClient() { return idClient; }
    public void setIdClient(Integer idClient) { this.idClient = idClient; }
    
    public Integer getIdAnnonce() { return idAnnonce; }
    public void setIdAnnonce(Integer idAnnonce) { this.idAnnonce = idAnnonce; }
} 