package com.example.controller;

import com.example.model.Administrateur;
import com.example.model.Client;
import com.example.model.User;
import com.example.repository.AdministrateurRepository;
import com.example.repository.ClientRepository;
import com.example.repository.UserRepository;
import jakarta.servlet.http.HttpSession;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private AdministrateurRepository administrateurRepository;

    @Autowired
    private com.example.service.CompteService compteService;

    @Autowired
    private com.example.repository.AchatAnnonceRepository achatAnnonceRepository;

    // --- Navigation ---

    @GetMapping("/")
    public String index() {
        return "redirect:/catalogue";
    }

    @GetMapping("/Catalogue")
    public String cataloguePage() {
        return "redirect:/catalogue";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String showRegisterForm() {
        return "login";
    }

    // --- Connexion ---

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpSession session) {

        User user = userRepository.findByEmail(email);

        // Comparaison directe du mot de passe (en clair)
        if (user != null && user.getPassword().equals(password)) {
            session.setAttribute("userConnecte", user);

            if (administrateurRepository.existsById(user.getId())) {
                return "redirect:/admin";
            }
            return "redirect:/catalogue";
        }
        
        return "redirect:/login?error";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/catalogue";
    }

    // --- Profil ---

    @GetMapping("/profil")
    public String userProfile(HttpSession session, Model model) {
        User user = (User) session.getAttribute("userConnecte");
        if (user == null) {
            return "redirect:/login";
        }

        if (administrateurRepository.existsById(user.getId())) {
            return "redirect:/admin";
        }

        model.addAttribute("user", user);
        
        Client client = clientRepository.findById(user.getId());
        if (client != null) {
            model.addAttribute("client", client);
        }

        List<String> achats = achatAnnonceRepository.findAchatsByClientId(user.getId());
        user.setAchats(achats);
        
        return "profil";
    }

    // --- Désinscription (suppression du compte client) ---

    @PostMapping("/supprimer-compte")
    public String supprimerCompte(HttpSession session) {
        User user = (User) session.getAttribute("userConnecte");
        if (user == null) {
            return "redirect:/login";
        }
        // Un administrateur ne se désinscrit pas via cette page
        if (administrateurRepository.existsById(user.getId())) {
            return "redirect:/admin";
        }

        compteService.supprimerCompte(user.getId());

        // On ferme la session : le compte n'existe plus
        session.invalidate();
        return "redirect:/catalogue";
    }

    // --- Enregistrement client ---

    @PostMapping("/register")
    public String register(@RequestParam String email,
                           @RequestParam String password,
                           @RequestParam String nom,
                           @RequestParam String prenom) {

        User user = new User();
        user.setEmail(email);
        user.setPassword(password);
        user.setNom(nom);
        user.setPrenom(prenom);
        
        // Ton repository gère l'ID auto-incrémenté et le retourne
        User savedUser = userRepository.save(user);

        Client client = new Client();
        client.setUser(savedUser);
        client.setIdUser(savedUser.getId()); // <-- AJOUT 1 : On donne l'ID auto-généré au client
        client.setSoldeVirtuel(0.0);         // <-- AJOUT 2 : On initialise son solde à 0
        clientRepository.save(client);

        return "redirect:/login";
    }

    @PostMapping("/register-client")
    public String registerClient(@RequestParam String email,
                                 @RequestParam String password,
                                 @RequestParam String nom,
                                 @RequestParam String prenom) {
        return register(email, password, nom, prenom);
    }

    // --- Enregistrement admin (accès restreint) ---

    @PostMapping("/register-admin")
    public String registerAdmin(@RequestParam String email,
                                @RequestParam String password,
                                @RequestParam String nom,
                                @RequestParam String prenom,
                                @RequestParam String niveau_acces,
                                HttpSession session) {

        User userConnecte = (User) session.getAttribute("userConnecte");
        if (userConnecte == null || !administrateurRepository.existsById(userConnecte.getId())) {
            return "redirect:/login";
        }

        User user = new User();
        user.setEmail(email);
        user.setPassword(password);
        user.setNom(nom);
        user.setPrenom(prenom);
        User savedUser = userRepository.save(user);

        Administrateur admin = new Administrateur();
        admin.setId_user(savedUser.getId());
        admin.setNiveau_acces(niveau_acces);
        administrateurRepository.save(admin);

        return "redirect:/admin";
    }

    // --- Page admin ---

    @GetMapping("/admin")
    public String adminPage(HttpSession session, Model model) {
        User user = (User) session.getAttribute("userConnecte");
        if (user != null && administrateurRepository.existsById(user.getId())) {
            // On regarde le niveau d'accès pour savoir si on montre le bouton Comptabilité
            Administrateur admin = administrateurRepository.findById(user.getId());
            String niveau = (admin != null) ? admin.getNiveau_acces() : null;
            boolean peutVoirCompta = "gestion_financiere".equals(niveau) || "super_admin".equals(niveau);
            model.addAttribute("peutVoirCompta", peutVoirCompta);
            return "admin";
        }
        return "redirect:/login";
    }

    @GetMapping("/register-client")
    public String showRegisterClientForm() {
        return "redirect:/register";
    }

    @GetMapping("/chat")
    public String chatPage() {
        return "chat";
    }
}