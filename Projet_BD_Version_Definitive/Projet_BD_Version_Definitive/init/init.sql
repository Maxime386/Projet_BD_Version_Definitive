-- Création de la base
CREATE DATABASE IF NOT EXISTS carshop;
USE carshop;

-- 1. Table UTILISATEUR
CREATE TABLE utilisateur (
    id_user        INT AUTO_INCREMENT PRIMARY KEY,
    nom            VARCHAR(100) NOT NULL,
    prenom         VARCHAR(100) NOT NULL,
    email          VARCHAR(255) NOT NULL UNIQUE,
    mot_de_passe   VARCHAR(255) NOT NULL,
    created_at     TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 2. Table CLIENT
CREATE TABLE client (
    id_user       INT PRIMARY KEY,
    solde_virtuel DECIMAL(10,2) DEFAULT 0.00 CHECK (solde_virtuel >= 0),
    CONSTRAINT fk_client_user
        FOREIGN KEY (id_user) REFERENCES utilisateur(id_user)
        ON DELETE CASCADE
);

-- 3. Table ADMINISTRATEUR
CREATE TABLE administrateur (
    id_user      INT PRIMARY KEY,
    niveau_acces ENUM('gestion_membres','gestion_financiere','super_admin') NOT NULL,
    CONSTRAINT fk_admin_user
        FOREIGN KEY (id_user) REFERENCES utilisateur(id_user)
        ON DELETE CASCADE
);

-- 4. Table MARQUE
CREATE TABLE marque (
    id_marque   INT AUTO_INCREMENT PRIMARY KEY,
    nom_marque  VARCHAR(100) NOT NULL UNIQUE
);

-- 5. Table MOTEUR
CREATE TABLE moteur (
    id_moteur         INT AUTO_INCREMENT PRIMARY KEY,
    type_motorisation ENUM('Essence','Diesel','Hybride') NOT NULL,
    architecture      VARCHAR(50)
);

-- 6. Table VEHICULE
CREATE TABLE vehicule (
    id_vehicule   INT AUTO_INCREMENT PRIMARY KEY,
    modele        VARCHAR(100) NOT NULL,
    annee         INT NOT NULL CHECK (annee BETWEEN 1950 AND 2100),
    kilometrage   INT NOT NULL CHECK (kilometrage >= 0),
    id_marque     INT NOT NULL,
    id_moteur     INT NOT NULL,
    CONSTRAINT fk_vehicule_marque
        FOREIGN KEY (id_marque) REFERENCES marque(id_marque)
        ON DELETE RESTRICT,
    CONSTRAINT fk_vehicule_moteur
        FOREIGN KEY (id_moteur) REFERENCES moteur(id_moteur)
        ON DELETE RESTRICT
);

-- 7. Table GESTION_USAGE (1-1 avec VEHICULE)
CREATE TABLE gestion_usage (
    id_usage             INT AUTO_INCREMENT PRIMARY KEY,
    consomation_moyenne  DECIMAL(5,2) CHECK (consomation_moyenne >= 0),
    autonomie            INT CHECK (autonomie >= 0),
    taxes_annuelles      DECIMAL(10,2) CHECK (taxes_annuelles >= 0),
    chevaux_fiscaux      INT CHECK (chevaux_fiscaux >= 0),
    id_vehicule          INT UNIQUE NOT NULL,
    CONSTRAINT fk_usage_vehicule
        FOREIGN KEY (id_vehicule) REFERENCES vehicule(id_vehicule)
        ON DELETE CASCADE
);

-- 8. Table PERFORMANCE (1-1 avec VEHICULE)
CREATE TABLE performance (
    id_perf                  INT AUTO_INCREMENT PRIMARY KEY,
    vitesse_pointe           INT CHECK (vitesse_pointe >= 0),
    rapport_poids_puissance  DECIMAL(7,3) CHECK (rapport_poids_puissance >= 0),
    id_vehicule              INT UNIQUE NOT NULL,
    CONSTRAINT fk_perf_vehicule
        FOREIGN KEY (id_vehicule) REFERENCES vehicule(id_vehicule)
        ON DELETE CASCADE
);

-- 9. Table ANNONCE
-- AJOUT : colonne `photo` (Hibernate la créait automatiquement via ddl-auto=update
-- à cause du champ `private String photo;` dans Annonce.java).
-- On la matérialise donc explicitement ici pour rester iso-fonctionnel.
CREATE TABLE annonce (
    id_annonce        INT AUTO_INCREMENT PRIMARY KEY,
    date_publication  DATE NOT NULL,
    prix_actuel       DECIMAL(12,2) NOT NULL CHECK (prix_actuel >= 0),
    statut            ENUM('Disponible','Vendu') NOT NULL DEFAULT 'Disponible',
    photo             VARCHAR(255),
    id_admin          INT NOT NULL,
    id_vehicule       INT UNIQUE NOT NULL,
    CONSTRAINT fk_annonce_admin
        FOREIGN KEY (id_admin) REFERENCES administrateur(id_user)
        ON DELETE RESTRICT,
    CONSTRAINT fk_annonce_vehicule
        FOREIGN KEY (id_vehicule) REFERENCES vehicule(id_vehicule)
        ON DELETE RESTRICT
);

-- 10. Table ACHAT_ANNONCE
CREATE TABLE achat_annonce (
    id_client   INT NOT NULL,
    id_annonce  INT PRIMARY KEY,
    date_achat  DATE NOT NULL DEFAULT (CURRENT_DATE),
    CONSTRAINT fk_achat_client
        FOREIGN KEY (id_client) REFERENCES client(id_user)
        ON DELETE RESTRICT,
    CONSTRAINT fk_achat_annonce
        FOREIGN KEY (id_annonce) REFERENCES annonce(id_annonce)
        ON DELETE RESTRICT
);