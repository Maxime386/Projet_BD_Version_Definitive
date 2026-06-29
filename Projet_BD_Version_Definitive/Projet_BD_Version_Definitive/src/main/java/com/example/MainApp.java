package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
 Porte d'entrée de l'application Spring Boot.
 Au démarrage Spring Boot va :
   - lancer un serveur HTTP sur le port 8080
   - se connecter à MySQL (via le DataSource auto-configuré)
   - enregistrer les routes des contrôleurs
 */
@SpringBootApplication
public class MainApp {

    public static void main(String[] args) {
        SpringApplication.run(MainApp.class, args);
        System.out.println("\n=== Application disponible sur http://localhost:8080/Catalogue ===\n");
    }
}
