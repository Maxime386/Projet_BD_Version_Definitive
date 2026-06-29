-- Admin
INSERT IGNORE INTO utilisateur (nom, prenom, email, mot_de_passe) VALUES ('Admin', 'Super', 'admin@elite.be', 'admin123');
INSERT IGNORE INTO administrateur (id_user, niveau_acces) VALUES (1, 'super_admin');

-- Client
INSERT IGNORE INTO utilisateur (id_user, nom, prenom, email, mot_de_passe) VALUES (2, 'Hubert', 'Kevin', 'client@gmail.be', 'client123');
INSERT INTO client (id_user, solde_virtuel) VALUES (2, 500000.00);

-- Comptable
INSERT IGNORE INTO utilisateur (id_user, nom, prenom, email, mot_de_passe) VALUES (3, 'Comptable', 'Super', 'compta@elite.be', 'compta123');
INSERT IGNORE INTO administrateur (id_user, niveau_acces) VALUES (3, 'gestion_financiere');

-- Marques
INSERT IGNORE INTO marque (nom_marque) VALUES ('VOLKSWAGEN');
INSERT IGNORE INTO marque (nom_marque) VALUES ('AUDI');
INSERT IGNORE INTO marque (nom_marque) VALUES ('BMW');
INSERT IGNORE INTO marque (nom_marque) VALUES ('FORD');
INSERT IGNORE INTO marque (nom_marque) VALUES ('PORSCHE');
INSERT IGNORE INTO marque (nom_marque) VALUES ('FERRARI');
INSERT IGNORE INTO marque (nom_marque) VALUES ('LAMBORGHINI');
INSERT IGNORE INTO marque (nom_marque) VALUES ('MERCEDES');

-- Moteurs
INSERT IGNORE INTO moteur (type_motorisation, architecture) VALUES ('Essence', 'V6');
INSERT IGNORE INTO moteur (type_motorisation, architecture) VALUES ('Diesel',  'V6');
INSERT IGNORE INTO moteur (type_motorisation, architecture) VALUES ('Essence', 'V8');
INSERT IGNORE INTO moteur (type_motorisation, architecture) VALUES ('Diesel',  'V8');
INSERT IGNORE INTO moteur (type_motorisation, architecture) VALUES ('Essence', 'V10');
INSERT IGNORE INTO moteur (type_motorisation, architecture) VALUES ('Diesel',  'V10');
INSERT IGNORE INTO moteur (type_motorisation, architecture) VALUES ('Essence', 'V12');
INSERT IGNORE INTO moteur (type_motorisation, architecture) VALUES ('Diesel',  'V12');
INSERT IGNORE INTO moteur (type_motorisation, architecture) VALUES ('Essence', 'L4');
INSERT IGNORE INTO moteur (type_motorisation, architecture) VALUES ('Diesel',  'L4');
INSERT IGNORE INTO moteur (type_motorisation, architecture) VALUES ('Essence', 'FLAT6');
INSERT IGNORE INTO moteur (type_motorisation, architecture) VALUES ('Essence', 'L5');
INSERT IGNORE INTO moteur (type_motorisation, architecture) VALUES ('Essence', 'V6 Hybride');
INSERT IGNORE INTO moteur (type_motorisation, architecture) VALUES ('Diesel',  'L6');

-- Véhicules
INSERT IGNORE INTO vehicule (modele, annee, kilometrage, id_marque, id_moteur) VALUES ('Shelby Cobra',   2016, 45000,  4, 1);
INSERT IGNORE INTO vehicule (modele, annee, kilometrage, id_marque, id_moteur) VALUES ('Avantador SVJ',  2016, 55000,  7, 7);
INSERT IGNORE INTO vehicule (modele, annee, kilometrage, id_marque, id_moteur) VALUES ('911 GT3 RS',     2023, 120000, 5, 11);
INSERT IGNORE INTO vehicule (modele, annee, kilometrage, id_marque, id_moteur) VALUES ('Golf 8',         2021, 45000,  1, 9);
INSERT IGNORE INTO vehicule (modele, annee, kilometrage, id_marque, id_moteur) VALUES ('Polo R-Line',    2022, 28000,  1, 9);
INSERT IGNORE INTO vehicule (modele, annee, kilometrage, id_marque, id_moteur) VALUES ('911 Carrera',    2015, 65000,  5, 11);
INSERT IGNORE INTO vehicule (modele, annee, kilometrage, id_marque, id_moteur) VALUES ('Passat SW',      2019, 95000,  1, 10);
INSERT IGNORE INTO vehicule (modele, annee, kilometrage, id_marque, id_moteur) VALUES ('Q5 Sportback',   2022, 35000,  2, 9);
INSERT IGNORE INTO vehicule (modele, annee, kilometrage, id_marque, id_moteur) VALUES ('Q8 S-Line',      2023, 15000,  2, 1);
INSERT IGNORE INTO vehicule (modele, annee, kilometrage, id_marque, id_moteur) VALUES ('RS3 Sportback',  2024, 500,    2, 12);
INSERT IGNORE INTO vehicule (modele, annee, kilometrage, id_marque, id_moteur) VALUES ('RS6 Avant',      2023, 12000,  2, 3);
INSERT IGNORE INTO vehicule (modele, annee, kilometrage, id_marque, id_moteur) VALUES ('F80',            2025, 50,     6, 13);
INSERT IGNORE INTO vehicule (modele, annee, kilometrage, id_marque, id_moteur) VALUES ('SP8 Roadster',   2024, 150,    6, 3);
INSERT IGNORE INTO vehicule (modele, annee, kilometrage, id_marque, id_moteur) VALUES ('Q3',             2021, 48000,  2, 9);
INSERT IGNORE INTO vehicule (modele, annee, kilometrage, id_marque, id_moteur) VALUES ('TT Coupe',       2019, 55000,  2, 9);
INSERT IGNORE INTO vehicule (modele, annee, kilometrage, id_marque, id_moteur) VALUES ('BUS TEC',        2019, 250000, 8, 14);

-- Gestion usage
INSERT IGNORE INTO gestion_usage (consomation_moyenne, autonomie, taxes_annuelles, chevaux_fiscaux, id_vehicule) VALUES (14.2, 422,  160,   45, 1);
INSERT IGNORE INTO gestion_usage (consomation_moyenne, autonomie, taxes_annuelles, chevaux_fiscaux, id_vehicule) VALUES (17.9, 450,  15000, 70, 2);
INSERT IGNORE INTO gestion_usage (consomation_moyenne, autonomie, taxes_annuelles, chevaux_fiscaux, id_vehicule) VALUES (13.2, 510,  12000, 42, 3);
INSERT IGNORE INTO gestion_usage (consomation_moyenne, autonomie, taxes_annuelles, chevaux_fiscaux, id_vehicule) VALUES (5.4,  820,  120,   7,  4);
INSERT IGNORE INTO gestion_usage (consomation_moyenne, autonomie, taxes_annuelles, chevaux_fiscaux, id_vehicule) VALUES (5.2,  750,  90,    5,  5);
INSERT IGNORE INTO gestion_usage (consomation_moyenne, autonomie, taxes_annuelles, chevaux_fiscaux, id_vehicule) VALUES (8.2,  680,  2500,  26, 6);
INSERT IGNORE INTO gestion_usage (consomation_moyenne, autonomie, taxes_annuelles, chevaux_fiscaux, id_vehicule) VALUES (4.8,  1100, 250,   8,  7);
INSERT IGNORE INTO gestion_usage (consomation_moyenne, autonomie, taxes_annuelles, chevaux_fiscaux, id_vehicule) VALUES (7.5,  850,  600,   12, 8);
INSERT IGNORE INTO gestion_usage (consomation_moyenne, autonomie, taxes_annuelles, chevaux_fiscaux, id_vehicule) VALUES (10.5, 720,  4500,  23, 9);
INSERT IGNORE INTO gestion_usage (consomation_moyenne, autonomie, taxes_annuelles, chevaux_fiscaux, id_vehicule) VALUES (9.0,  580,  3500,  29, 10);
INSERT IGNORE INTO gestion_usage (consomation_moyenne, autonomie, taxes_annuelles, chevaux_fiscaux, id_vehicule) VALUES (12.5, 610,  10000, 51, 11);
INSERT IGNORE INTO gestion_usage (consomation_moyenne, autonomie, taxes_annuelles, chevaux_fiscaux, id_vehicule) VALUES (11.0, 420,  25000, 95, 12);
INSERT IGNORE INTO gestion_usage (consomation_moyenne, autonomie, taxes_annuelles, chevaux_fiscaux, id_vehicule) VALUES (12.9, 500,  18000, 68, 13);
INSERT IGNORE INTO gestion_usage (consomation_moyenne, autonomie, taxes_annuelles, chevaux_fiscaux, id_vehicule) VALUES (6.8,  880,  400,   9,  14);
INSERT IGNORE INTO gestion_usage (consomation_moyenne, autonomie, taxes_annuelles, chevaux_fiscaux, id_vehicule) VALUES (7.0,  710,  800,   11, 15);
INSERT IGNORE INTO gestion_usage (consomation_moyenne, autonomie, taxes_annuelles, chevaux_fiscaux, id_vehicule) VALUES (40,   650,  2000,  11, 16);

-- Performance
INSERT IGNORE INTO performance (vitesse_pointe, rapport_poids_puissance, id_vehicule) VALUES (275, 3.23, 1);
INSERT IGNORE INTO performance (vitesse_pointe, rapport_poids_puissance, id_vehicule) VALUES (350, 1.98, 2);
INSERT IGNORE INTO performance (vitesse_pointe, rapport_poids_puissance, id_vehicule) VALUES (296, 2.76, 3);
INSERT IGNORE INTO performance (vitesse_pointe, rapport_poids_puissance, id_vehicule) VALUES (214, 8.40, 4);
INSERT IGNORE INTO performance (vitesse_pointe, rapport_poids_puissance, id_vehicule) VALUES (195, 10.20, 5);
INSERT IGNORE INTO performance (vitesse_pointe, rapport_poids_puissance, id_vehicule) VALUES (290, 4.20, 6);
INSERT IGNORE INTO performance (vitesse_pointe, rapport_poids_puissance, id_vehicule) VALUES (210, 9.10, 7);
INSERT IGNORE INTO performance (vitesse_pointe, rapport_poids_puissance, id_vehicule) VALUES (230, 8.20, 8);
INSERT IGNORE INTO performance (vitesse_pointe, rapport_poids_puissance, id_vehicule) VALUES (250, 7.10, 9);
INSERT IGNORE INTO performance (vitesse_pointe, rapport_poids_puissance, id_vehicule) VALUES (250, 3.90, 10);
INSERT IGNORE INTO performance (vitesse_pointe, rapport_poids_puissance, id_vehicule) VALUES (305, 3.45, 11);
INSERT IGNORE INTO performance (vitesse_pointe, rapport_poids_puissance, id_vehicule) VALUES (350, 1.27, 12);
INSERT IGNORE INTO performance (vitesse_pointe, rapport_poids_puissance, id_vehicule) VALUES (340, 2.10, 13);
INSERT IGNORE INTO performance (vitesse_pointe, rapport_poids_puissance, id_vehicule) VALUES (210, 9.50, 14);
INSERT IGNORE INTO performance (vitesse_pointe, rapport_poids_puissance, id_vehicule) VALUES (250, 6.20, 15);
INSERT IGNORE INTO performance (vitesse_pointe, rapport_poids_puissance, id_vehicule) VALUES (90,  45.5, 16);

-- Annonces
INSERT IGNORE INTO annonce (date_publication, prix_actuel, statut, id_admin, id_vehicule, photo) VALUES ('2024-04-04', 75000,   'Disponible', 1, 1,  'FordShelbyCobra.png');
INSERT IGNORE INTO annonce (date_publication, prix_actuel, statut, id_admin, id_vehicule, photo) VALUES ('2026-04-21', 550000,  'Disponible', 1, 2,  'LamborghiniAvantador.png');
INSERT IGNORE INTO annonce (date_publication, prix_actuel, statut, id_admin, id_vehicule, photo) VALUES ('2026-04-21', 320000,  'Disponible', 1, 3,  'Porsche911GT3.png');
INSERT IGNORE INTO annonce (date_publication, prix_actuel, statut, id_admin, id_vehicule, photo) VALUES ('2026-04-21', 24500,   'Disponible', 1, 4,  'VWGolf.png');
INSERT IGNORE INTO annonce (date_publication, prix_actuel, statut, id_admin, id_vehicule, photo) VALUES ('2026-04-21', 19000,   'Disponible', 1, 5,  'VWPolo.png');
INSERT IGNORE INTO annonce (date_publication, prix_actuel, statut, id_admin, id_vehicule, photo) VALUES ('2026-04-21', 85000,   'Disponible', 1, 6,  'PorscheCarreraGT.png');
INSERT IGNORE INTO annonce (date_publication, prix_actuel, statut, id_admin, id_vehicule, photo) VALUES ('2026-04-21', 21000,   'Vendu',      1, 7,  'VWPassat.png');
INSERT IGNORE INTO annonce (date_publication, prix_actuel, statut, id_admin, id_vehicule, photo) VALUES ('2026-04-21', 45000,   'Disponible', 1, 8,  'AudiQ5.png');
INSERT IGNORE INTO annonce (date_publication, prix_actuel, statut, id_admin, id_vehicule, photo) VALUES ('2026-04-21', 85000,   'Disponible', 1, 9,  'AudiQ8.png');
INSERT IGNORE INTO annonce (date_publication, prix_actuel, statut, id_admin, id_vehicule, photo) VALUES ('2026-04-21', 78000,   'Disponible', 1, 10, 'AudiRS3.png');
INSERT IGNORE INTO annonce (date_publication, prix_actuel, statut, id_admin, id_vehicule, photo) VALUES ('2026-04-21', 145000,  'Disponible', 1, 11, 'AUDIRS6.png');
INSERT IGNORE INTO annonce (date_publication, prix_actuel, statut, id_admin, id_vehicule, photo) VALUES ('2026-04-21', 3600000, 'Disponible', 1, 12, 'FerrariF80.png');
INSERT IGNORE INTO annonce (date_publication, prix_actuel, statut, id_admin, id_vehicule, photo) VALUES ('2026-04-21', 2500000, 'Disponible', 1, 13, 'FerrariSP8.png');
INSERT IGNORE INTO annonce (date_publication, prix_actuel, statut, id_admin, id_vehicule, photo) VALUES ('2026-04-21', 38000,   'Disponible', 1, 14, 'AudiQ3.png');
INSERT IGNORE INTO annonce (date_publication, prix_actuel, statut, id_admin, id_vehicule, photo) VALUES ('2026-04-21', 35000,   'Disponible', 1, 15, 'AudiTT.png');
INSERT IGNORE INTO annonce (date_publication, prix_actuel, statut, id_admin, id_vehicule, photo) VALUES ('2026-04-21', 120000,  'Disponible', 1, 16, 'BusTec.png');