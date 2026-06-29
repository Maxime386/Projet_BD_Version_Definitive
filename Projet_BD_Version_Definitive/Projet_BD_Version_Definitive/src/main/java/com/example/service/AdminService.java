package com.example.service;

import com.example.model.AchatAnnonce;
import com.example.model.Annonce;
import com.example.model.Client;
import com.example.model.User;
import com.example.repository.AchatAnnonceRepository;
import com.example.repository.AnnonceRepository;
import com.example.repository.ClientRepository;
import com.example.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AdminService {

    @Autowired
    private AnnonceRepository annonceRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private AchatAnnonceRepository achatAnnonceRepository;

    public List<User> get_all_user() {
        return userRepository.findAll();
    }

    @Transactional
    public List<AchatAnnonce> get_purchase_user(Integer idUser) {
        return achatAnnonceRepository.findByClientIdUser(idUser);
    }

    public String crediter_client(Integer idUser, int montant) {
        if (montant <= 0) {
            return "ERREUR : Montant <=0";
        }

        Client client = clientRepository.findById(idUser);
        if (client == null) {
            return "ERREUR client";
        }

        clientRepository.crediterSolde(idUser, montant);
        return "VALIDE : +" + montant + "€ credites au client " + idUser;
    }

    public List<Annonce> get_all_annonces() {
        return annonceRepository.findAll();
    }
}
