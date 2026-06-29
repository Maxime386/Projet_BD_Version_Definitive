package com.example.service;

import com.example.repository.AchatAnnonceRepository;
import com.example.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CompteService {

    @Autowired
    private AchatAnnonceRepository achatAnnonceRepository;

    @Autowired
    private UserRepository userRepository;

    /**
     * Désinscription : supprime définitivement le compte d'un client.
     *
     * Ordre important (à cause de la contrainte FK ON DELETE RESTRICT
     * entre achat_annonce et client) :
     *   1) on supprime les liens d'achat du client dans achat_annonce ;
     *      -> les annonces, elles, NE sont PAS touchées : elles restent 'Vendu'
     *         et ne réapparaissent donc pas dans le catalogue.
     *   2) on supprime l'utilisateur ; la suppression du client est automatique
     *      grâce au ON DELETE CASCADE entre client et utilisateur.
     *
     * Le tout est @Transactional : si une étape échoue, rien n'est supprimé.
     */
    @Transactional
    public void supprimerCompte(Integer idUser) {
        achatAnnonceRepository.deleteByClientId(idUser);
        userRepository.deleteById(idUser);
    }
}
