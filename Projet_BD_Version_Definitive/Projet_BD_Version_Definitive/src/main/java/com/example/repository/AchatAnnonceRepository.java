package com.example.repository;

import com.example.model.AchatAnnonce;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


@Repository
public class AchatAnnonceRepository {

    @Autowired
    private DataSource dataSource;

    //reçoit les données de mysql et crée l'objet 
    private AchatAnnonce link_data(ResultSet rs) throws SQLException {
        AchatAnnonce a = new AchatAnnonce();
        a.setId_annonce(rs.getInt("id_annonce"));
        a.setId_client(rs.getInt("id_client"));
        Date d = rs.getDate("date_achat");
        a.setDate_achat(d != null ? d.toString() : null);
        return a;
    }

    //retourne une list des annonces
    public List<AchatAnnonce> findAll() {
        String sql = "SELECT id_annonce, id_client, date_achat FROM achat_annonce";
        List<AchatAnnonce> list = new ArrayList<>();
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource);
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) { //résultat de la requête
                while (rs.next()) list.add(link_data(rs)); //add dans la list passant par maprow
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL findAll achat_annonce", e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource); //terminer la connexion
        }
        return list;
    }

    //findByClientIdUser
    public List<AchatAnnonce> findByClientIdUser(Integer idUser) {
        String sql = "SELECT id_annonce, id_client, date_achat "
                   + "FROM achat_annonce WHERE id_client = ?";
        List<AchatAnnonce> list = new ArrayList<>();
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, idUser);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) list.add(link_data(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL findByClientIdUser achat_annonce id=" + idUser, e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
        return list;
    }

    //sauvegarder une annonce (fait office de insert)
    public AchatAnnonce save(AchatAnnonce a) {
        String sql = "INSERT INTO achat_annonce (id_client, id_annonce, date_achat) "
                   + "VALUES (?, ?, ?)";
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, a.getId_client());
                ps.setInt(2, a.getId_annonce());
                if (a.getDate_achat() != null) {
                    ps.setDate(3, Date.valueOf(a.getDate_achat()));
                } else {
                    ps.setNull(3, Types.DATE);
                }
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL INSERT achat_annonce", e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource); //terminer la connexion
        }
        return a;
    }

    //supprimer par id
    public void deleteById(Integer idAnnonce) {
        String sql = "DELETE FROM achat_annonce WHERE id_annonce = ?";
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, idAnnonce);
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL DELETE achat_annonce id=" + idAnnonce, e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }

    //supprimer tous les achats d'un client (pour la désinscription).
    //IMPORTANT : on ne touche PAS au statut des annonces -> elles restent 'Vendu'.
    public void deleteByClientId(Integer idClient) {
        String sql = "DELETE FROM achat_annonce WHERE id_client = ?";
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, idClient);
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL DELETE achat_annonce client=" + idClient, e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }

    public List<String> findAchatsByClientId(Integer clientId) {
        String sql = "SELECT CONCAT(m.nom_marque, ' ', v.modele) " +
                    "FROM achat_annonce aa " +
                    "JOIN annonce a ON aa.id_annonce = a.id_annonce " +
                    "JOIN vehicule v ON a.id_vehicule = v.id_vehicule " +
                    "JOIN marque m ON v.id_marque = m.id_marque " +
                    "WHERE aa.id_client = ?";
        List<String> achats = new ArrayList<>();
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, clientId);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) achats.add(rs.getString(1));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL achats client id=" + clientId, e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
        return achats;
    }

    // Le montant d'une vente = prix_actuel de l'annonce achetée
    // Chiffre d'affaires par mois pour une année donnée.
    // Renvoie un tableau de 12 cases : [0]=janvier ... [11]=décembre.
    public double[] chiffreAffairesMensuel(int annee) {
        double[] mois = new double[12]; // initialisé à 0.0
        String sql =
            "SELECT MONTH(ac.date_achat) AS mois, SUM(an.prix_actuel) AS ca " + //on calcule le sum prix de chaque mois
            "FROM achat_annonce ac " +
            "INNER JOIN annonce an ON an.id_annonce = ac.id_annonce " +
            "WHERE YEAR(ac.date_achat) = ? " +
            "GROUP BY MONTH(ac.date_achat)";
        Connection conn = null;
        try {
            conn = DataSourceUtils.getConnection(dataSource);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, annee);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        int m = rs.getInt("mois");          // 1..12
                        double ca = rs.getDouble("ca");
                        if (m >= 1 && m <= 12) mois[m - 1] = ca; //le mois doit être compris entre 1 et 12
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur SQL chiffreAffairesMensuel annee=" + annee, e);
        } finally {
            if (conn != null) DataSourceUtils.releaseConnection(conn, dataSource);
        }
        return mois;
    }

    // Chiffre d'affaires annuel = somme des ventes de l'année.
    public double chiffreAffairesAnnuel(int annee) {
        double total = 0.0;
        for (double m : chiffreAffairesMensuel(annee)) total += m; //on parcourt tout les mois de l'année dont chaque mois à un prix
        return total;
    }
}