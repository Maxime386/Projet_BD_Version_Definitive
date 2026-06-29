package com.example.service;

import com.example.DTO.AchatRequest;
import com.example.model.AchatAnnonce;
import com.example.model.Annonce;
import com.example.model.Client;
import com.example.repository.AchatAnnonceRepository;
import com.example.repository.AnnonceRepository;
import com.example.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class AchatService {

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private AnnonceRepository annonceRepository;

    @Autowired
    private AchatAnnonceRepository achatAnnonceRepository;

    /*
     @Transactional garantit que les 3 opérations ci-dessous (débit du solde,
     changement de statut, enregistrement de l'achat) sont atomiques :
     si l'une échoue, toutes sont annulées (rollback).
    */
    @Transactional
    public void validerAchat(AchatRequest request) {
        if (request.getIdClient() == null || request.getIdAnnonce() == null) {
            throw new IllegalArgumentException("Les identifiants du client et de l'annonce sont obligatoires.");
        }

        Client client = clientRepository.findById(request.getIdClient());
        if (client == null) {
            throw new IllegalStateException("Erreur : Compte client introuvable.");
        }

        Annonce annonce = annonceRepository.findById(request.getIdAnnonce());
        if (annonce == null) {
            throw new IllegalStateException("Erreur : Cette annonce n'existe pas.");
        }

        if (!"Disponible".equals(annonce.getStatut())) {
            throw new IllegalStateException("Désolé, ce véhicule d'exception a déjà été vendu.");
        }

        double prix = annonce.getPrix_actuel();

        if (client.getSoldeVirtuel() < prix) {
            throw new IllegalStateException(
                "Fonds insuffisants. Votre solde actuel est de " + client.getSoldeVirtuel() + "€.");
        }

        // 1. Débit du solde du client
        client.setSoldeVirtuel(client.getSoldeVirtuel() - prix); //modifier le solde
        clientRepository.save(client); //sauvegarder le nouveau solde

        // 2. Passage de l'annonce en statut "Vendu"
        annonceRepository.changerStatut(annonce.getID_annonce(), "Vendu");

        // 3. Enregistrement de la transaction dans achat_annonce
        AchatAnnonce achat = new AchatAnnonce();
        achat.setId_client(request.getIdClient());
        achat.setId_annonce(request.getIdAnnonce());
        achat.setDate_achat(LocalDate.now().toString());
        achatAnnonceRepository.save(achat);
    }
}
